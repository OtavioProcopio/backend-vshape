package bit3.union.vshape.diet.service;

import bit3.union.vshape.diet.domain.Alimento;
import bit3.union.vshape.diet.dto.AlimentoResponseDTO;
import bit3.union.vshape.diet.dto.CreateAlimentoDTO;
import bit3.union.vshape.diet.exception.AlimentoNotFoundException;
import bit3.union.vshape.diet.mapper.AlimentoMapper;
import bit3.union.vshape.diet.repository.AlimentoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Service responsável pela lógica de negócio relacionada aos Alimentos.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AlimentoService {

    private final AlimentoRepository alimentoRepository;

    /**
     * Lista todos os alimentos disponíveis.
     */
    @Transactional(readOnly = true)
    public List<AlimentoResponseDTO> listarTodos() {
        log.info("Listando todos os alimentos");
        return alimentoRepository.findAll().stream()
            .map(AlimentoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Lista todos os alimentos padrão do sistema.
     */
    @Transactional(readOnly = true)
    public List<AlimentoResponseDTO> listarPadroes() {
        log.info("Listando alimentos padrão");
        return alimentoRepository.findByPadraoTrue().stream()
            .map(AlimentoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Busca alimentos por categoria.
     */
    @Transactional(readOnly = true)
    public List<AlimentoResponseDTO> buscarPorCategoria(String categoria) {
        log.info("Buscando alimentos da categoria: {}", categoria);
        return alimentoRepository.findByCategoria(categoria).stream()
            .map(AlimentoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Busca alimentos por nome (busca parcial).
     */
    @Transactional(readOnly = true)
    public List<AlimentoResponseDTO> buscarPorNome(String nome) {
        log.info("Buscando alimentos com nome contendo: {}", nome);
        return alimentoRepository.findByNomeContaining(nome).stream()
            .map(AlimentoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Busca um alimento por ID.
     */
    @Transactional(readOnly = true)
    public AlimentoResponseDTO buscarPorId(UUID id) {
        log.info("Buscando alimento com ID: {}", id);
        Alimento alimento = alimentoRepository.findById(id)
            .orElseThrow(() -> new AlimentoNotFoundException(id));
        return AlimentoMapper.toResponseDTO(alimento);
    }

    /**
     * Busca uma entidade Alimento por ID.
     * Usado internamente por outros serviços.
     */
    @Transactional(readOnly = true)
    public Alimento buscarEntidadePorId(UUID id) {
        return alimentoRepository.findById(id)
            .orElseThrow(() -> new AlimentoNotFoundException(id));
    }

    /**
     * Cria um novo alimento personalizado.
     */
    @Transactional
    public AlimentoResponseDTO criar(CreateAlimentoDTO dto) {
        log.info("Criando novo alimento: {}", dto.nome());

        Alimento alimento = AlimentoMapper.toEntity(dto);
        alimento.setPadrao(false);
        
        Alimento salvo = alimentoRepository.save(alimento);
        log.info("Alimento criado com sucesso. ID: {}", salvo.getId());
        
        return AlimentoMapper.toResponseDTO(salvo);
    }

    /**
     * Deleta um alimento personalizado.
     * Não é permitido deletar alimentos padrão.
     */
    @Transactional
    public void deletar(UUID id) {
        log.info("Deletando alimento com ID: {}", id);
        
        Alimento alimento = alimentoRepository.findById(id)
            .orElseThrow(() -> new AlimentoNotFoundException(id));

        if (alimento.getPadrao()) {
            throw new IllegalStateException("Não é permitido deletar alimentos padrão do sistema");
        }

        alimentoRepository.delete(alimento);
        log.info("Alimento deletado com sucesso. ID: {}", id);
    }
}
