package bit3.union.vshape.diet.service;

import bit3.union.vshape.diet.domain.Dieta;
import bit3.union.vshape.diet.domain.Refeicao;
import bit3.union.vshape.diet.domain.RefeicaoDieta;
import bit3.union.vshape.diet.domain.UsuarioDieta;
import bit3.union.vshape.diet.dto.*;
import bit3.union.vshape.diet.exception.DietaNotFoundException;
import bit3.union.vshape.diet.mapper.DietaMapper;
import bit3.union.vshape.diet.mapper.RefeicaoMapper;
import bit3.union.vshape.diet.repository.DietaRepository;
import bit3.union.vshape.diet.repository.UsuarioDietaRepository;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service responsável pela lógica de negócio de Dietas.
 */
@Service
public class DietaService {

    private final DietaRepository dietaRepository;
    private final UsuarioDietaRepository usuarioDietaRepository;
    private final UserRepository userRepository;

    public DietaService(DietaRepository dietaRepository,
                        UsuarioDietaRepository usuarioDietaRepository,
                        UserRepository userRepository) {
        this.dietaRepository = dietaRepository;
        this.usuarioDietaRepository = usuarioDietaRepository;
        this.userRepository = userRepository;
    }

    /**
     * Busca todas as dietas padrão do sistema.
     *
     * @return lista de dietas padrão
     */
    @Transactional(readOnly = true)
    public List<DietaSummaryDTO> listarDietasPadroes() {
        return dietaRepository.findByPadraoTrue().stream()
            .map(DietaMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca dietas padrão por objetivo.
     *
     * @param objetivo objetivo da dieta
     * @return lista de dietas padrão
     */
    @Transactional(readOnly = true)
    public List<DietaSummaryDTO> listarDietasPadroesPorObjetivo(UserGoalType objetivo) {
        return dietaRepository.findByPadraoTrueAndObjetivo(objetivo).stream()
            .map(DietaMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca dietas personalizadas de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas personalizadas
     */
    @Transactional(readOnly = true)
    public List<DietaSummaryDTO> listarDietasDoUsuario(UUID usuarioId) {
        return dietaRepository.findByUsuarioId(usuarioId).stream()
            .map(DietaMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca todas as dietas disponíveis para o usuário (padrões + personalizadas).
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas
     */
    @Transactional(readOnly = true)
    public List<DietaSummaryDTO> listarTodasDisponiveis(UUID usuarioId) {
        List<Dieta> dietas = new ArrayList<>();
        dietas.addAll(dietaRepository.findByPadraoTrue());
        dietas.addAll(dietaRepository.findByUsuarioId(usuarioId));

        return dietas.stream()
            .map(DietaMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca uma dieta por ID com todos os detalhes.
     *
     * @param id ID da dieta
     * @return dieta completa
     * @throws DietaNotFoundException se não encontrada
     */
    @Transactional(readOnly = true)
    public DietaResponseDTO buscarPorId(UUID id) {
        Dieta dieta = dietaRepository.findById(id)
            .orElseThrow(() -> new DietaNotFoundException("Dieta não encontrada com ID: " + id));
        return DietaMapper.toResponseDTO(dieta);
    }

    /**
     * Cria uma nova dieta personalizada para um usuário.
     *
     * @param usuarioId ID do usuário
     * @param dto dados da dieta
     * @return dieta criada
     * @throws UserNotFoundException se usuário não encontrado
     */
    @Transactional
    public DietaResponseDTO criar(UUID usuarioId, CreateDietaDTO dto) {
        User usuario = userRepository.findById(usuarioId)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        Dieta dieta = Dieta.builder()
            .nome(dto.nome())
            .descricao(dto.descricao())
            .objetivo(dto.objetivo())
            .caloriasTotais(dto.caloriasTotais())
            .proteinaTotalGramas(dto.proteinaTotalGramas())
            .carboidratoTotalGramas(dto.carboidratoTotalGramas())
            .gorduraTotalGramas(dto.gorduraTotalGramas())
            .padrao(false)
            .usuario(usuario)
            .refeicoes(new ArrayList<>())
            .build();

        // Adiciona refeições à dieta
        if (dto.refeicoes() != null && !dto.refeicoes().isEmpty()) {
            for (CreateRefeicaoComOrdemDTO refeicaoDTO : dto.refeicoes()) {
                Refeicao refeicao = RefeicaoMapper.toEntity(refeicaoDTO.refeicao());

                RefeicaoDieta refeicaoDieta = RefeicaoDieta.builder()
                    .refeicao(refeicao)
                    .ordem(refeicaoDTO.ordem())
                    .build();

                dieta.adicionarRefeicao(refeicaoDieta);
            }
        }

        dieta = dietaRepository.save(dieta);
        return DietaMapper.toResponseDTO(dieta);
    }

    /**
     * Atualiza uma dieta existente.
     * Apenas dietas personalizadas podem ser atualizadas.
     *
     * @param id ID da dieta
     * @param usuarioId ID do usuário (para validação de propriedade)
     * @param dto dados atualizados
     * @return dieta atualizada
     * @throws DietaNotFoundException se não encontrada
     * @throws IllegalArgumentException se tentar atualizar dieta padrão ou de outro usuário
     */
    @Transactional
    public DietaResponseDTO atualizar(UUID id, UUID usuarioId, UpdateDietaDTO dto) {
        Dieta dieta = dietaRepository.findById(id)
            .orElseThrow(() -> new DietaNotFoundException("Dieta não encontrada com ID: " + id));

        if (Boolean.TRUE.equals(dieta.getPadrao())) {
            throw new IllegalArgumentException("Dietas padrão do sistema não podem ser editadas");
        }

        if (dieta.getUsuario() == null || !dieta.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException("Usuário não tem permissão para editar esta dieta");
        }

        // Atualiza campos se fornecidos
        if (dto.nome() != null) {
            dieta.setNome(dto.nome());
        }
        if (dto.descricao() != null) {
            dieta.setDescricao(dto.descricao());
        }
        if (dto.objetivo() != null) {
            dieta.setObjetivo(dto.objetivo());
        }
        if (dto.caloriasTotais() != null) {
            dieta.setCaloriasTotais(dto.caloriasTotais());
        }
        if (dto.proteinaTotalGramas() != null) {
            dieta.setProteinaTotalGramas(dto.proteinaTotalGramas());
        }
        if (dto.carboidratoTotalGramas() != null) {
            dieta.setCarboidratoTotalGramas(dto.carboidratoTotalGramas());
        }
        if (dto.gorduraTotalGramas() != null) {
            dieta.setGorduraTotalGramas(dto.gorduraTotalGramas());
        }

        // Atualiza refeições se fornecidas
        if (dto.refeicoes() != null) {
            // Remove todas as refeições atuais
            dieta.getRefeicoes().clear();

            // Adiciona novas refeições
            for (CreateRefeicaoComOrdemDTO refeicaoDTO : dto.refeicoes()) {
                Refeicao refeicao = RefeicaoMapper.toEntity(refeicaoDTO.refeicao());

                RefeicaoDieta refeicaoDieta = RefeicaoDieta.builder()
                    .refeicao(refeicao)
                    .ordem(refeicaoDTO.ordem())
                    .build();

                dieta.adicionarRefeicao(refeicaoDieta);
            }
        }

        dieta = dietaRepository.save(dieta);
        return DietaMapper.toResponseDTO(dieta);
    }

    /**
     * Deleta uma dieta personalizada.
     * Apenas dietas personalizadas podem ser deletadas.
     *
     * @param id ID da dieta
     * @param usuarioId ID do usuário (para validação de propriedade)
     * @throws DietaNotFoundException se não encontrada
     * @throws IllegalArgumentException se tentar deletar dieta padrão ou de outro usuário
     */
    @Transactional
    public void deletar(UUID id, UUID usuarioId) {
        Dieta dieta = dietaRepository.findById(id)
            .orElseThrow(() -> new DietaNotFoundException("Dieta não encontrada com ID: " + id));

        if (Boolean.TRUE.equals(dieta.getPadrao())) {
            throw new IllegalArgumentException("Dietas padrão do sistema não podem ser deletadas");
        }

        if (dieta.getUsuario() == null || !dieta.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException("Usuário não tem permissão para deletar esta dieta");
        }

        dietaRepository.delete(dieta);
    }

    /**
     * Adiciona uma dieta à rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @param dietaId ID da dieta
     * @throws UserNotFoundException se usuário não encontrado
     * @throws DietaNotFoundException se dieta não encontrada
     * @throws IllegalArgumentException se dieta já está na rotina
     */
    @Transactional
    public void adicionarDietaAoUsuario(UUID usuarioId, UUID dietaId) {
        User usuario = userRepository.findById(usuarioId)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        Dieta dieta = dietaRepository.findById(dietaId)
            .orElseThrow(() -> new DietaNotFoundException("Dieta não encontrada com ID: " + dietaId));

        usuarioDietaRepository.desativarDietasAtivas(usuarioId);

        UsuarioDieta usuarioDieta = usuarioDietaRepository.findByUsuarioIdAndDietaId(usuarioId, dietaId)
            .map(existing -> {
                existing.setAtiva(true);
                return existing;
            })
            .orElseGet(() -> UsuarioDieta.builder()
                .usuario(usuario)
                .dieta(dieta)
                .ativa(true)
                .build());

        usuarioDietaRepository.save(usuarioDieta);
    }

    /**
     * Remove uma dieta da rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @param dietaId ID da dieta
     * @throws IllegalArgumentException se dieta não está na rotina
     */
    @Transactional
    public void removerDietaDoUsuario(UUID usuarioId, UUID dietaId) {
        UsuarioDieta usuarioDieta = usuarioDietaRepository.findByUsuarioIdAndDietaId(usuarioId, dietaId)
            .orElseThrow(() -> new IllegalArgumentException("Dieta não está na rotina do usuário"));

        usuarioDietaRepository.delete(usuarioDieta);
    }

    /**
     * Lista as dietas ativas na rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas ativas
     */
    @Transactional(readOnly = true)
    public List<DietaSummaryDTO> listarDietasAtivasDoUsuario(UUID usuarioId) {
        return usuarioDietaRepository.findByUsuarioIdAndAtivaTrue(usuarioId).stream()
            .map(ud -> DietaMapper.toSummaryDTO(ud.getDieta()))
            .collect(Collectors.toList());
    }
}
