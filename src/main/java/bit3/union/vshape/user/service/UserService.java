package bit3.union.vshape.user.service;

import bit3.union.vshape.shared.exception.ActiveGoalAlreadyExistsException;
import bit3.union.vshape.shared.exception.UserAlreadyExistsException;
import bit3.union.vshape.shared.exception.UserGoalNotFoundException;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.*;
import bit3.union.vshape.user.dto.*;
import bit3.union.vshape.user.mapper.BodyRecordMapper;
import bit3.union.vshape.user.mapper.UserGoalMapper;
import bit3.union.vshape.user.mapper.UserMapper;
import bit3.union.vshape.user.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Serviço responsável por gerenciar usuários e seus dados relacionados.
 * 
 * <p>Gerencia operações de CRUD para usuários, perfis, preferências, objetivos e registros corporais.
 * Implementa regras de negócio como:
 * <ul>
 *   <li>Email único por usuário</li>
 *   <li>Apenas um objetivo ativo por vez</li>
 *   <li>Notificações condicionadas a horário de treino</li>
 *   <li>Histórico evolutivo de registros corporais</li>
 * </ul>
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final UserPreferencesRepository userPreferencesRepository;
    private final UserGoalRepository userGoalRepository;
    private final UserBodyRecordRepository userBodyRecordRepository;
    private final UserLicenseRepository userLicenseRepository;

    public UserService(UserRepository userRepository,
                       UserProfileRepository userProfileRepository,
                       UserPreferencesRepository userPreferencesRepository,
                       UserGoalRepository userGoalRepository,
                       UserBodyRecordRepository userBodyRecordRepository,
                       UserLicenseRepository userLicenseRepository) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.userPreferencesRepository = userPreferencesRepository;
        this.userGoalRepository = userGoalRepository;
        this.userBodyRecordRepository = userBodyRecordRepository;
        this.userLicenseRepository = userLicenseRepository;
    }

    /**
     * Cria um novo usuário com perfil e preferências padrão.
     * 
     * @param dto dados de cadastro do usuário
     * @return UserResponseDTO com dados do usuário criado
     * @throws UserAlreadyExistsException se email já estiver cadastrado
     */
    @Transactional
    public UserResponseDTO createUser(CreateUserDTO dto) {
        // Validar email único
        if (userRepository.existsByEmail(dto.email())) {
            throw new UserAlreadyExistsException(dto.email());
        }

        // Criar usuário
        User user = new User(dto.email(), dto.password());
        user = userRepository.save(user);

        // Criar perfil
        UserProfile profile = new UserProfile(
            user,
            dto.nome(),
            dto.dataNascimento(),
            dto.sexoBiologico(),
            dto.alturaCm()
        );
        profile = userProfileRepository.save(profile);

        // Criar preferências padrão
        UserPreferences preferences = new UserPreferences(user);
        userPreferencesRepository.save(preferences);

        // Criar licença FREE
        UserLicense license = new UserLicense(user, LicenseType.FREE);
        userLicenseRepository.save(license);

        return UserMapper.toResponseDTO(user, profile);
    }

    /**
     * Adiciona um novo objetivo ao usuário.
     * 
     * @param userId identificador do usuário
     * @param dto dados do objetivo
     * @return UserGoalResponseDTO com objetivo criado
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional
    public UserGoalResponseDTO addGoal(UUID userId, CreateUserGoalDTO dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserGoal goal = new UserGoal(user, dto.tipo(), dto.descricao());
        goal = userGoalRepository.save(goal);

        return UserGoalMapper.toResponseDTO(goal);
    }

    /**
     * Ativa um objetivo específico e desativa todos os outros do usuário.
     * Garante que apenas um objetivo esteja ativo por vez.
     * 
     * @param goalId identificador do objetivo
     * @return UserGoalResponseDTO com objetivo ativado
     * @throws UserGoalNotFoundException se objetivo não for encontrado
     * @throws ActiveGoalAlreadyExistsException se já existir outro objetivo ativo
     */
    @Transactional
    public UserGoalResponseDTO activateGoal(UUID goalId) {
        UserGoal goal = userGoalRepository.findById(goalId)
            .orElseThrow(() -> new UserGoalNotFoundException(goalId));

        // Verificar se já existe objetivo ativo para o usuário
        userGoalRepository.findByUserIdAndAtivoTrue(goal.getUser().getId())
            .ifPresent(activeGoal -> {
                if (!activeGoal.getId().equals(goalId)) {
                    throw new ActiveGoalAlreadyExistsException();
                }
            });

        // Desativar todos os objetivos do usuário
        List<UserGoal> userGoals = userGoalRepository.findByUserId(goal.getUser().getId());
        userGoals.forEach(g -> g.setAtivo(false));
        userGoalRepository.saveAll(userGoals);

        // Ativar o objetivo selecionado
        goal.setAtivo(true);
        goal = userGoalRepository.save(goal);

        return UserGoalMapper.toResponseDTO(goal);
    }

    /**
     * Adiciona um registro corporal ao histórico do usuário.
     * 
     * @param userId identificador do usuário
     * @param dto dados do registro (peso e medidas)
     * @return BodyRecordResponseDTO com registro criado
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional
    public BodyRecordResponseDTO addBodyRecord(UUID userId, CreateBodyRecordDTO dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserBodyRecord record = new UserBodyRecord(user, dto.pesoKg());
        record.setCinturaCm(dto.cinturaCm());
        record.setQuadrilCm(dto.quadrilCm());
        record.setPeitoCm(dto.peitoCm());
        record.setBracoCm(dto.bracoCm());
        record.setPernaCm(dto.pernaCm());

        record = userBodyRecordRepository.save(record);

        return BodyRecordMapper.toResponseDTO(record);
    }

    /**
     * Busca o registro corporal mais recente do usuário.
     * 
     * @param userId identificador do usuário
     * @return BodyRecordResponseDTO ou null se não houver registros
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public BodyRecordResponseDTO getLatestBodyRecord(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        return userBodyRecordRepository.findLatestByUserId(userId)
            .map(BodyRecordMapper::toResponseDTO)
            .orElse(null);
    }

    /**
     * Busca o histórico completo de registros corporais do usuário.
     * 
     * @param userId identificador do usuário
     * @return lista de BodyRecordResponseDTO ordenada do mais recente ao mais antigo
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public List<BodyRecordResponseDTO> getBodyRecordHistory(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        return userBodyRecordRepository.findByUserIdOrderByDataRegistroDesc(userId)
            .stream()
            .map(BodyRecordMapper::toResponseDTO)
            .toList();
    }

    /**
     * Busca usuário por ID com seu perfil.
     * 
     * @param userId identificador do usuário
     * @return UserResponseDTO com dados do usuário
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public UserResponseDTO getUserById(UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserProfile profile = userProfileRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Perfil não encontrado para o usuário"));

        return UserMapper.toResponseDTO(user, profile);
    }

    /**
     * Lista todos os objetivos do usuário (ativos e inativos).
     * 
     * @param userId identificador do usuário
     * @return lista de UserGoalResponseDTO
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public List<UserGoalResponseDTO> getUserGoals(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        return userGoalRepository.findByUserId(userId)
            .stream()
            .map(UserGoalMapper::toResponseDTO)
            .toList();
    }

    /**
     * Atualiza o perfil do usuário.
     * 
     * @param userId identificador do usuário
     * @param dto dados de atualização (campos opcionais)
     * @return UserResponseDTO com dados atualizados
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional
    public UserResponseDTO updateUserProfile(UUID userId, UpdateUserProfileDTO dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserProfile profile = userProfileRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Perfil não encontrado para o usuário"));

        // Atualizar campos do perfil
        if (dto.nome() != null) {
            profile.setNome(dto.nome());
        }
        if (dto.dataNascimento() != null) {
            profile.setDataNascimento(dto.dataNascimento());
        }
        if (dto.sexoBiologico() != null) {
            profile.setSexoBiologico(dto.sexoBiologico());
        }
        if (dto.alturaCm() != null) {
            profile.setAlturaCm(dto.alturaCm());
        }

        profile = userProfileRepository.save(profile);

        return UserMapper.toResponseDTO(user, profile);
    }

    /**
     * Atualiza preferências do usuário.
     * Regra: notificações só podem estar ativas se houver horário de treino definido.
     * 
     * @param userId identificador do usuário
     * @param dto dados de preferências
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional
    public void updateUserPreferences(UUID userId, UpdateUserPreferencesDTO dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserPreferences preferences = userPreferencesRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Preferências não encontradas para o usuário"));

        // Atualizar preferências
        if (dto.notificacoesAtivas() != null) {
            preferences.setNotificacoesAtivas(dto.notificacoesAtivas());
        }
        if (dto.horarioTreino() != null) {
            preferences.setHorarioTreino(dto.horarioTreino());
        }

        // Regra de negócio: notificações só podem estar ativas se há horário de treino
        if (Boolean.TRUE.equals(preferences.getNotificacoesAtivas()) && preferences.getHorarioTreino() == null) {
            preferences.setNotificacoesAtivas(false);
        }

        userPreferencesRepository.save(preferences);
    }

    /**
     * Busca o objetivo ativo do usuário.
     * 
     * @param userId identificador do usuário
     * @return UserGoalResponseDTO ou null se não houver objetivo ativo
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public UserGoalResponseDTO getActiveGoal(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        return userGoalRepository.findByUserIdAndAtivoTrue(userId)
            .map(UserGoalMapper::toResponseDTO)
            .orElse(null);
    }

    /**
     * Busca o dashboard agregado do usuário.
     * Retorna visão completa: perfil, preferências, objetivo ativo e último registro corporal.
     * 
     * @param userId identificador do usuário
     * @return UserDashboardDTO com todas as informações agregadas
     * @throws UserNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public UserDashboardDTO getUserDashboard(UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        UserProfile profile = userProfileRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Perfil não encontrado para o usuário"));

        UserPreferences preferences = userPreferencesRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Preferências não encontradas para o usuário"));

        // Buscar objetivo ativo (pode não existir)
        UserDashboardDTO.ActiveGoalInfo activeGoalInfo = userGoalRepository.findByUserIdAndAtivoTrue(userId)
            .map(goal -> new UserDashboardDTO.ActiveGoalInfo(
                goal.getId(),
                goal.getTipo().name(),
                goal.getDescricao()
            ))
            .orElse(null);

        // Buscar último registro corporal (pode não existir)
        UserDashboardDTO.LatestBodyRecordInfo latestBodyRecordInfo = userBodyRecordRepository.findLatestByUserId(userId)
            .map(record -> new UserDashboardDTO.LatestBodyRecordInfo(
                record.getId(),
                record.getPesoKg() != null ? record.getPesoKg().toString() : null,
                record.getCinturaCm() != null ? record.getCinturaCm().toString() : null,
                record.getQuadrilCm() != null ? record.getQuadrilCm().toString() : null,
                record.getPeitoCm() != null ? record.getPeitoCm().toString() : null,
                record.getBracoCm() != null ? record.getBracoCm().toString() : null,
                record.getPernaCm() != null ? record.getPernaCm().toString() : null,
                record.getDataRegistro().toString()
            ))
            .orElse(null);

        return new UserDashboardDTO(
            user.getId(),
            user.getEmail(),
            new UserDashboardDTO.ProfileInfo(
                profile.getNome(),
                profile.getDataNascimento(),
                profile.getSexoBiologico(),
                profile.getAlturaCm()
            ),
            new UserDashboardDTO.PreferencesInfo(
                preferences.getNotificacoesAtivas(),
                preferences.getHorarioTreino()
            ),
            activeGoalInfo,
            latestBodyRecordInfo
        );
    }
}
