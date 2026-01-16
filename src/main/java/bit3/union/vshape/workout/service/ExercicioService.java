package bit3.union.vshape.workout.service;

import bit3.union.vshape.workout.domain.Exercicio;
import bit3.union.vshape.workout.dto.CreateExercicioDTO;
import bit3.union.vshape.workout.dto.ExercicioResponseDTO;
import bit3.union.vshape.workout.exception.ExercicioNotFoundException;
import bit3.union.vshape.workout.mapper.ExercicioMapper;
import bit3.union.vshape.workout.repository.ExercicioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service responsável pela lógica de negócio de Exercicios.
 */
@Service
public class ExercicioService {

    private final ExercicioRepository exercicioRepository;

    public ExercicioService(ExercicioRepository exercicioRepository) {
        this.exercicioRepository = exercicioRepository;
    }

    /**
     * Busca todos os exercícios (padrão e personalizados).
     *
     * @return lista de exercícios
     */
    @Transactional(readOnly = true)
    public List<ExercicioResponseDTO> listarTodos() {
        return exercicioRepository.findAll().stream()
            .map(ExercicioMapper::toResponseDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca todos os exercícios padrão do sistema.
     *
     * @return lista de exercícios padrão
     */
    @Transactional(readOnly = true)
    public List<ExercicioResponseDTO> listarPadroes() {
        return exercicioRepository.findByPadraoTrue().stream()
            .map(ExercicioMapper::toResponseDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca um exercício por ID.
     *
     * @param id ID do exercício
     * @return exercício encontrado
     * @throws ExercicioNotFoundException se não encontrado
     */
    @Transactional(readOnly = true)
    public ExercicioResponseDTO buscarPorId(UUID id) {
        Exercicio exercicio = exercicioRepository.findById(id)
            .orElseThrow(() -> new ExercicioNotFoundException("Exercício não encontrado com ID: " + id));
        return ExercicioMapper.toResponseDTO(exercicio);
    }

    /**
     * Busca exercícios por músculo alvo.
     *
     * @param musculoAlvo músculo alvo
     * @return lista de exercícios
     */
    @Transactional(readOnly = true)
    public List<ExercicioResponseDTO> buscarPorMusculoAlvo(String musculoAlvo) {
        return exercicioRepository.findByMusculoAlvoIgnoreCase(musculoAlvo).stream()
            .map(ExercicioMapper::toResponseDTO)
            .collect(Collectors.toList());
    }

    /**
     * Busca exercícios por equipamento.
     *
     * @param equipamento equipamento
     * @return lista de exercícios
     */
    @Transactional(readOnly = true)
    public List<ExercicioResponseDTO> buscarPorEquipamento(String equipamento) {
        return exercicioRepository.findByEquipamentoIgnoreCase(equipamento).stream()
            .map(ExercicioMapper::toResponseDTO)
            .collect(Collectors.toList());
    }

    /**
     * Cria um novo exercício personalizado.
     * Usuários podem criar exercícios customizados para seus treinos.
     *
     * @param dto dados do exercício
     * @return exercício criado
     */
    @Transactional
    public ExercicioResponseDTO criar(CreateExercicioDTO dto) {
        Exercicio exercicio = ExercicioMapper.toEntity(dto);
        exercicio = exercicioRepository.save(exercicio);
        return ExercicioMapper.toResponseDTO(exercicio);
    }

    /**
     * Deleta um exercício personalizado.
     * Exercícios padrão do sistema não podem ser deletados.
     *
     * @param id ID do exercício
     * @throws ExercicioNotFoundException se não encontrado
     * @throws IllegalArgumentException se tentar deletar exercício padrão
     */
    @Transactional
    public void deletar(UUID id) {
        Exercicio exercicio = exercicioRepository.findById(id)
            .orElseThrow(() -> new ExercicioNotFoundException("Exercício não encontrado com ID: " + id));

        if (Boolean.TRUE.equals(exercicio.getPadrao())) {
            throw new IllegalArgumentException("Exercícios padrão do sistema não podem ser deletados");
        }

        exercicioRepository.delete(exercicio);
    }

    /**
     * Busca uma entidade Exercicio por ID (uso interno).
     *
     * @param id ID do exercício
     * @return entidade Exercicio
     * @throws ExercicioNotFoundException se não encontrado
     */
    @Transactional(readOnly = true)
    public Exercicio buscarEntidadePorId(UUID id) {
        return exercicioRepository.findById(id)
            .orElseThrow(() -> new ExercicioNotFoundException("Exercício não encontrado com ID: " + id));
    }
}
