package bit3.union.vshape.workout.service;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import bit3.union.vshape.workout.domain.Exercicio;
import bit3.union.vshape.workout.domain.ExercicioTreino;
import bit3.union.vshape.workout.domain.Treino;
import bit3.union.vshape.workout.domain.UsuarioTreino;
import bit3.union.vshape.workout.dto.*;
import bit3.union.vshape.workout.exception.TreinoNotFoundException;
import bit3.union.vshape.workout.mapper.TreinoMapper;
import bit3.union.vshape.workout.repository.TreinoRepository;
import bit3.union.vshape.workout.repository.UsuarioTreinoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service responsável pela lógica de negócio de Treinos.
 */
@Service
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final UsuarioTreinoRepository usuarioTreinoRepository;
    private final ExercicioService exercicioService;
    private final UserRepository userRepository;

    public TreinoService(TreinoRepository treinoRepository,
                         UsuarioTreinoRepository usuarioTreinoRepository,
                         ExercicioService exercicioService,
                         UserRepository userRepository) {
        this.treinoRepository = treinoRepository;
        this.usuarioTreinoRepository = usuarioTreinoRepository;
        this.exercicioService = exercicioService;
        this.userRepository = userRepository;
    }

    /**
     * Busca todos os treinos padrão do sistema.
     *
     * @return lista de treinos padrão
     */
    @Transactional(readOnly = true)
    public List<TreinoSummaryDTO> listarTreinosPadroes() {
        return treinoRepository.findByPadraoTrue().stream()
            .map(TreinoMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca treinos padrão por objetivo.
     *
     * @param objetivo objetivo do treino
     * @return lista de treinos padrão
     */
    @Transactional(readOnly = true)
    public List<TreinoSummaryDTO> listarTreinosPadroesPorObjetivo(UserGoalType objetivo) {
        return treinoRepository.findByPadraoTrueAndObjetivo(objetivo).stream()
            .map(TreinoMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca treinos personalizados de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos personalizados
     */
    @Transactional(readOnly = true)
    public List<TreinoSummaryDTO> listarTreinosDoUsuario(UUID usuarioId) {
        return treinoRepository.findByUsuarioId(usuarioId).stream()
            .map(TreinoMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca todos os treinos disponíveis para o usuário (padrões + personalizados).
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos
     */
    @Transactional(readOnly = true)
    public List<TreinoSummaryDTO> listarTodosDisponiveis(UUID usuarioId) {
        List<Treino> treinos = new ArrayList<>();
        treinos.addAll(treinoRepository.findByPadraoTrue());
        treinos.addAll(treinoRepository.findByUsuarioId(usuarioId));

        return treinos.stream()
            .map(TreinoMapper::toSummaryDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca um treino por ID com todos os detalhes.
     *
     * @param id ID do treino
     * @return treino completo
     * @throws TreinoNotFoundException se não encontrado
     */
    @Transactional(readOnly = true)
    public TreinoResponseDTO buscarPorId(UUID id) {
        Treino treino = treinoRepository.findById(id)
            .orElseThrow(() -> new TreinoNotFoundException("Treino não encontrado com ID: " + id));
        return TreinoMapper.toResponseDTO(treino);
    }

    /**
     * Cria um novo treino personalizado para um usuário.
     *
     * @param usuarioId ID do usuário
     * @param dto dados do treino
     * @return treino criado
     * @throws UserNotFoundException se usuário não encontrado
     */
    @Transactional
    public TreinoResponseDTO criar(UUID usuarioId, CreateTreinoDTO dto) {
        User usuario = userRepository.findById(usuarioId)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        Treino treino = Treino.builder()
            .nome(dto.nome())
            .descricao(dto.descricao())
            .objetivo(dto.objetivo())
            .padrao(false)
            .usuario(usuario)
            .exercicios(new ArrayList<>())
            .build();

        // Adiciona exercícios ao treino
        if (dto.exercicios() != null && !dto.exercicios().isEmpty()) {
            for (AddExercicioTreinoDTO exercicioDTO : dto.exercicios()) {
                Exercicio exercicio = exercicioService.buscarEntidadePorId(exercicioDTO.exercicioId());

                ExercicioTreino exercicioTreino = ExercicioTreino.builder()
                    .exercicio(exercicio)
                    .ordem(exercicioDTO.ordem())
                    .series(exercicioDTO.series())
                    .repeticoes(exercicioDTO.repeticoes())
                    .cargaKg(exercicioDTO.cargaKg())
                    .descansoSegundos(exercicioDTO.descansoSegundos())
                    .observacoes(exercicioDTO.observacoes())
                    .build();

                treino.adicionarExercicio(exercicioTreino);
            }
        }

        treino = treinoRepository.save(treino);
        return TreinoMapper.toResponseDTO(treino);
    }

    /**
     * Atualiza um treino existente.
     * Apenas treinos personalizados podem ser atualizados.
     *
     * @param id ID do treino
     * @param usuarioId ID do usuário (para validação de propriedade)
     * @param dto dados atualizados
     * @return treino atualizado
     * @throws TreinoNotFoundException se não encontrado
     * @throws IllegalArgumentException se tentar atualizar treino padrão ou de outro usuário
     */
    @Transactional
    public TreinoResponseDTO atualizar(UUID id, UUID usuarioId, UpdateTreinoDTO dto) {
        Treino treino = treinoRepository.findById(id)
            .orElseThrow(() -> new TreinoNotFoundException("Treino não encontrado com ID: " + id));

        if (Boolean.TRUE.equals(treino.getPadrao())) {
            throw new IllegalArgumentException("Treinos padrão do sistema não podem ser editados");
        }

        if (treino.getUsuario() == null || !treino.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException("Usuário não tem permissão para editar este treino");
        }

        // Atualiza campos se fornecidos
        if (dto.nome() != null) {
            treino.setNome(dto.nome());
        }
        if (dto.descricao() != null) {
            treino.setDescricao(dto.descricao());
        }
        if (dto.objetivo() != null) {
            treino.setObjetivo(dto.objetivo());
        }

        // Atualiza exercícios se fornecidos
        if (dto.exercicios() != null) {
            // Remove todos os exercícios atuais
            treino.getExercicios().clear();

            // Adiciona novos exercícios
            for (AddExercicioTreinoDTO exercicioDTO : dto.exercicios()) {
                Exercicio exercicio = exercicioService.buscarEntidadePorId(exercicioDTO.exercicioId());

                ExercicioTreino exercicioTreino = ExercicioTreino.builder()
                    .exercicio(exercicio)
                    .ordem(exercicioDTO.ordem())
                    .series(exercicioDTO.series())
                    .repeticoes(exercicioDTO.repeticoes())
                    .cargaKg(exercicioDTO.cargaKg())
                    .descansoSegundos(exercicioDTO.descansoSegundos())
                    .observacoes(exercicioDTO.observacoes())
                    .build();

                treino.adicionarExercicio(exercicioTreino);
            }
        }

        treino = treinoRepository.save(treino);
        return TreinoMapper.toResponseDTO(treino);
    }

    /**
     * Deleta um treino personalizado.
     * Apenas treinos personalizados podem ser deletados.
     *
     * @param id ID do treino
     * @param usuarioId ID do usuário (para validação de propriedade)
     * @throws TreinoNotFoundException se não encontrado
     * @throws IllegalArgumentException se tentar deletar treino padrão ou de outro usuário
     */
    @Transactional
    public void deletar(UUID id, UUID usuarioId) {
        Treino treino = treinoRepository.findById(id)
            .orElseThrow(() -> new TreinoNotFoundException("Treino não encontrado com ID: " + id));

        if (Boolean.TRUE.equals(treino.getPadrao())) {
            throw new IllegalArgumentException("Treinos padrão do sistema não podem ser deletados");
        }

        if (treino.getUsuario() == null || !treino.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException("Usuário não tem permissão para deletar este treino");
        }

        treinoRepository.delete(treino);
    }

    /**
     * Adiciona um treino à rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @param treinoId ID do treino
     * @throws UserNotFoundException se usuário não encontrado
     * @throws TreinoNotFoundException se treino não encontrado
     * @throws IllegalArgumentException se treino já está na rotina
     */
    @Transactional
    public void adicionarTreinoAoUsuario(UUID usuarioId, UUID treinoId) {
        User usuario = userRepository.findById(usuarioId)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        Treino treino = treinoRepository.findById(treinoId)
            .orElseThrow(() -> new TreinoNotFoundException("Treino não encontrado com ID: " + treinoId));

        usuarioTreinoRepository.desativarTreinosAtivos(usuarioId);

        UsuarioTreino usuarioTreino = usuarioTreinoRepository.findByUsuarioIdAndTreinoId(usuarioId, treinoId)
            .map(existing -> {
                existing.setAtivo(true);
                return existing;
            })
            .orElseGet(() -> UsuarioTreino.builder()
                .usuario(usuario)
                .treino(treino)
                .ativo(true)
                .build());

        usuarioTreinoRepository.save(usuarioTreino);
    }

    /**
     * Remove um treino da rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @param treinoId ID do treino
     * @throws IllegalArgumentException se treino não está na rotina
     */
    @Transactional
    public void removerTreinoDoUsuario(UUID usuarioId, UUID treinoId) {
        UsuarioTreino usuarioTreino = usuarioTreinoRepository.findByUsuarioIdAndTreinoId(usuarioId, treinoId)
            .orElseThrow(() -> new IllegalArgumentException("Treino não está na rotina do usuário"));

        usuarioTreinoRepository.delete(usuarioTreino);
    }

    /**
     * Lista os treinos ativos na rotina do usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos ativos
     */
    @Transactional(readOnly = true)
    public List<TreinoSummaryDTO> listarTreinosAtivosDoUsuario(UUID usuarioId) {
        return usuarioTreinoRepository.findByUsuarioIdAndAtivoTrue(usuarioId).stream()
            .map(ut -> TreinoMapper.toSummaryDTO(ut.getTreino()))
            .collect(Collectors.toList());
    }
}
