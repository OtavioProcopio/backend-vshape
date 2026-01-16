package bit3.union.vshape.diet.controller;

import bit3.union.vshape.diet.dto.AddAlimentoRefeicaoDTO;
import bit3.union.vshape.diet.dto.AlimentoRefeicaoDTO;
import bit3.union.vshape.diet.dto.CreateRefeicaoDTO;
import bit3.union.vshape.diet.dto.RefeicaoResponseDTO;
import bit3.union.vshape.diet.service.RefeicaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controller REST para gerenciamento de Refeições.
 * Endpoint base: /api/refeicoes
 */
@RestController
@RequestMapping("/api/refeicoes")
@RequiredArgsConstructor
@Tag(name = "Refeições", description = "Endpoints para gerenciamento de refeições")
public class RefeicaoController {

    private final RefeicaoService refeicaoService;

    /**
     * Lista todas as refeições disponíveis.
     */
    @GetMapping
    @Operation(summary = "Listar todas as refeições", description = "Retorna lista de todas as refeições disponíveis (padrão e personalizadas)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de refeições retornada com sucesso")
    })
    public ResponseEntity<List<RefeicaoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(refeicaoService.listarTodas());
    }

    /**
     * Lista todas as refeições padrão do sistema.
     */
    @GetMapping("/padroes")
    @Operation(summary = "Listar refeições padrão", description = "Retorna lista de refeições padrão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de refeições padrão retornada com sucesso")
    })
    public ResponseEntity<List<RefeicaoResponseDTO>> listarPadroes() {
        return ResponseEntity.ok(refeicaoService.listarPadroes());
    }

    /**
     * Busca uma refeição por ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Retorna detalhes de uma refeição específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Refeição encontrada"),
        @ApiResponse(responseCode = "404", description = "Refeição não encontrada")
    })
    public ResponseEntity<RefeicaoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(refeicaoService.buscarPorId(id));
    }

    /**
     * Cria uma nova refeição personalizada.
     */
    @PostMapping
    @Operation(summary = "Criar refeição", description = "Cria uma nova refeição personalizada")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Refeição criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<RefeicaoResponseDTO> criar(@Valid @RequestBody CreateRefeicaoDTO dto) {
        RefeicaoResponseDTO criada = refeicaoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    /**
     * Adiciona um alimento a uma refeição.
     */
    @PostMapping("/{id}/alimentos")
    @Operation(summary = "Adicionar alimento", description = "Adiciona um alimento a uma refeição")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Alimento adicionado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "403", description = "Requer assinatura premium"),
        @ApiResponse(responseCode = "404", description = "Refeição ou alimento não encontrado")
    })
    public ResponseEntity<AlimentoRefeicaoDTO> adicionarAlimento(
        @PathVariable UUID id,
        @Valid @RequestBody AddAlimentoRefeicaoDTO dto
    ) {
        AlimentoRefeicaoDTO adicionado = refeicaoService.adicionarAlimento(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(adicionado);
    }

    /**
     * Remove um alimento de uma refeição.
     */
    @DeleteMapping("/{id}/alimentos/{alimentoRefeicaoId}")
    @Operation(summary = "Remover alimento", description = "Remove um alimento de uma refeição")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Alimento removido com sucesso"),
        @ApiResponse(responseCode = "403", description = "Requer assinatura premium"),
        @ApiResponse(responseCode = "404", description = "Refeição ou alimento não encontrado")
    })
    public ResponseEntity<Void> removerAlimento(
        @PathVariable UUID id,
        @PathVariable UUID alimentoRefeicaoId
    ) {
        refeicaoService.removerAlimento(id, alimentoRefeicaoId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Deleta uma refeição personalizada.
     * Não permite deletar refeições padrão.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar refeição", description = "Deleta uma refeição personalizada (não permite deletar refeições padrão)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Refeição deletada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa de deletar refeição padrão"),
        @ApiResponse(responseCode = "403", description = "Requer assinatura premium"),
        @ApiResponse(responseCode = "404", description = "Refeição não encontrada")
    })
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        refeicaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
