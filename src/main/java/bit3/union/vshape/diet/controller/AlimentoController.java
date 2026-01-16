package bit3.union.vshape.diet.controller;

import bit3.union.vshape.diet.dto.AlimentoResponseDTO;
import bit3.union.vshape.diet.dto.CreateAlimentoDTO;
import bit3.union.vshape.diet.service.AlimentoService;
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
 * Controller REST para gerenciamento de Alimentos.
 * Endpoint base: /api/alimentos
 */
@RestController
@RequestMapping("/api/alimentos")
@RequiredArgsConstructor
@Tag(name = "Alimentos", description = "Endpoints para gerenciamento de alimentos")
public class AlimentoController {

    private final AlimentoService alimentoService;

    /**
     * Lista todos os alimentos disponíveis.
     */
    @GetMapping
    @Operation(summary = "Listar todos os alimentos", description = "Retorna lista de todos os alimentos disponíveis (padrão e personalizados)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alimentos retornada com sucesso")
    })
    public ResponseEntity<List<AlimentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(alimentoService.listarTodos());
    }

    /**
     * Lista todos os alimentos padrão do sistema.
     */
    @GetMapping("/padroes")
    @Operation(summary = "Listar alimentos padrão", description = "Retorna lista de alimentos padrão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alimentos padrão retornada com sucesso")
    })
    public ResponseEntity<List<AlimentoResponseDTO>> listarPadroes() {
        return ResponseEntity.ok(alimentoService.listarPadroes());
    }

    /**
     * Busca alimentos por categoria.
     */
    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Buscar por categoria", description = "Retorna lista de alimentos de uma categoria específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alimentos retornada com sucesso")
    })
    public ResponseEntity<List<AlimentoResponseDTO>> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(alimentoService.buscarPorCategoria(categoria));
    }

    /**
     * Busca alimentos por nome (busca parcial).
     */
    @GetMapping("/buscar")
    @Operation(summary = "Buscar por nome", description = "Busca alimentos cujo nome contenha o texto informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alimentos retornada com sucesso")
    })
    public ResponseEntity<List<AlimentoResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(alimentoService.buscarPorNome(nome));
    }

    /**
     * Busca um alimento por ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Retorna detalhes de um alimento específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Alimento encontrado"),
        @ApiResponse(responseCode = "404", description = "Alimento não encontrado")
    })
    public ResponseEntity<AlimentoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(alimentoService.buscarPorId(id));
    }

    /**
     * Cria um novo alimento personalizado.
     */
    @PostMapping
    @Operation(summary = "Criar alimento", description = "Cria um novo alimento personalizado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Alimento criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "403", description = "Requer assinatura premium")
    })
    public ResponseEntity<AlimentoResponseDTO> criar(@Valid @RequestBody CreateAlimentoDTO dto) {
        AlimentoResponseDTO criado = alimentoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Deleta um alimento personalizado.
     * Não permite deletar alimentos padrão.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar alimento", description = "Deleta um alimento personalizado (não permite deletar alimentos padrão)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Alimento deletado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa de deletar alimento padrão"),
        @ApiResponse(responseCode = "403", description = "Requer assinatura premium"),
        @ApiResponse(responseCode = "404", description = "Alimento não encontrado")
    })
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        alimentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
