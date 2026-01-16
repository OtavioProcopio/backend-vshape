package bit3.union.vshape.diet.service;

import bit3.union.vshape.diet.domain.Alimento;
import bit3.union.vshape.diet.domain.AlimentoRefeicao;
import bit3.union.vshape.diet.domain.Refeicao;
import bit3.union.vshape.diet.dto.AddAlimentoRefeicaoDTO;
import bit3.union.vshape.diet.dto.AlimentoRefeicaoDTO;
import bit3.union.vshape.diet.dto.CreateRefeicaoDTO;
import bit3.union.vshape.diet.dto.RefeicaoResponseDTO;
import bit3.union.vshape.diet.exception.RefeicaoNotFoundException;
import bit3.union.vshape.diet.mapper.AlimentoRefeicaoMapper;
import bit3.union.vshape.diet.mapper.RefeicaoMapper;
import bit3.union.vshape.diet.repository.RefeicaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Service responsável pela lógica de negócio relacionada às Refeições.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RefeicaoService {

    private final RefeicaoRepository refeicaoRepository;
    private final AlimentoService alimentoService;

    /**
     * Lista todas as refeições disponíveis.
     */
    @Transactional(readOnly = true)
    public List<RefeicaoResponseDTO> listarTodas() {
        log.info("Listando todas as refeições");
        return refeicaoRepository.findAll().stream()
            .map(RefeicaoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Lista todas as refeições padrão do sistema.
     */
    @Transactional(readOnly = true)
    public List<RefeicaoResponseDTO> listarPadroes() {
        log.info("Listando refeições padrão");
        return refeicaoRepository.findByPadraoTrue().stream()
            .map(RefeicaoMapper::toResponseDTO)
            .toList();
    }

    /**
     * Busca uma refeição por ID.
     */
    @Transactional(readOnly = true)
    public RefeicaoResponseDTO buscarPorId(UUID id) {
        log.info("Buscando refeição com ID: {}", id);
        Refeicao refeicao = refeicaoRepository.findById(id)
            .orElseThrow(() -> new RefeicaoNotFoundException("Refeição com ID " + id + " não encontrada"));
        return RefeicaoMapper.toResponseDTO(refeicao);
    }

    /**
     * Busca uma entidade Refeicao por ID.
     * Usado internamente por outros serviços.
     */
    @Transactional(readOnly = true)
    public Refeicao buscarEntidadePorId(UUID id) {
        return refeicaoRepository.findById(id)
            .orElseThrow(() -> new RefeicaoNotFoundException("Refeição com ID " + id + " não encontrada"));
    }

    /**
     * Cria uma nova refeição personalizada.
     */
    @Transactional
    public RefeicaoResponseDTO criar(CreateRefeicaoDTO dto) {
        log.info("Criando nova refeição: {}", dto.nome());

        Refeicao refeicao = RefeicaoMapper.toEntity(dto);
        refeicao.setPadrao(false);
        
        Refeicao salva = refeicaoRepository.save(refeicao);
        log.info("Refeição criada com sucesso. ID: {}", salva.getId());
        
        return RefeicaoMapper.toResponseDTO(salva);
    }

    /**
     * Adiciona um alimento a uma refeição.
     */
    @Transactional
    public AlimentoRefeicaoDTO adicionarAlimento(UUID refeicaoId, AddAlimentoRefeicaoDTO dto) {
        log.info("Adicionando alimento {} à refeição {}", dto.alimentoId(), refeicaoId);

        Refeicao refeicao = buscarEntidadePorId(refeicaoId);
        Alimento alimento = alimentoService.buscarEntidadePorId(dto.alimentoId());

        AlimentoRefeicao alimentoRefeicao = AlimentoRefeicao.builder()
            .refeicao(refeicao)
            .alimento(alimento)
            .quantidadeGramas(dto.quantidadeGramas())
            .build();

        alimentoRefeicao.calcularValoresNutricionais();
        refeicao.adicionarAlimento(alimentoRefeicao);
        
        refeicaoRepository.save(refeicao);
        log.info("Alimento adicionado com sucesso à refeição");

        return AlimentoRefeicaoMapper.toDTO(alimentoRefeicao);
    }

    /**
     * Remove um alimento de uma refeição.
     */
    @Transactional
    public void removerAlimento(UUID refeicaoId, UUID alimentoRefeicaoId) {
        log.info("Removendo alimento {} da refeição {}", alimentoRefeicaoId, refeicaoId);

        Refeicao refeicao = buscarEntidadePorId(refeicaoId);
        
        AlimentoRefeicao alimentoRefeicao = refeicao.getAlimentos().stream()
            .filter(ar -> ar.getId().equals(alimentoRefeicaoId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Alimento não encontrado na refeição"));

        refeicao.removerAlimento(alimentoRefeicao);
        refeicaoRepository.save(refeicao);
        
        log.info("Alimento removido com sucesso da refeição");
    }

    /**
     * Deleta uma refeição personalizada.
     * Não é permitido deletar refeições padrão.
     */
    @Transactional
    public void deletar(UUID id) {
        log.info("Deletando refeição com ID: {}", id);
        
        Refeicao refeicao = buscarEntidadePorId(id);

        if (refeicao.getPadrao()) {
            throw new IllegalStateException("Não é permitido deletar refeições padrão do sistema");
        }

        refeicaoRepository.delete(refeicao);
        log.info("Refeição deletada com sucesso. ID: {}", id);
    }
}
