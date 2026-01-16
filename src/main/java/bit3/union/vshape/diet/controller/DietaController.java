package bit3.union.vshape.diet.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.RequirePremium;
import bit3.union.vshape.diet.dto.CreateDietaDTO;
import bit3.union.vshape.diet.dto.DietaResponseDTO;
import bit3.union.vshape.diet.dto.DietaSummaryDTO;
import bit3.union.vshape.diet.dto.UpdateDietaDTO;
import bit3.union.vshape.diet.service.DietaService;
import bit3.union.vshape.shared.enums.UserGoalType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controller REST para gerenciamento de dietas.
 */
@RestController
@RequestMapping("/api/diet/dietas")
@Tag(name = "Diet - Dietas", description = "Gerenciamento de dietas e planos alimentares")
public class DietaController {

    private final DietaService dietaService;

    public DietaController(DietaService dietaService) {
        this.dietaService = dietaService;
    }

    /**
     * Lista todas as dietas padrão do sistema.
     */
    @GetMapping("/padroes")
    @Operation(summary = "Listar dietas padrão", description = "Retorna todas as dietas padrão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<DietaSummaryDTO>> listarDietasPadroes() {
        return ResponseEntity.ok(dietaService.listarDietasPadroes());
    }

    /**
     * Lista dietas padrão por objetivo.
     */
    @GetMapping("/padroes/objetivo/{objetivo}")
    @Operation(summary = "Listar dietas padrão por objetivo", description = "Retorna dietas padrão filtradas por objetivo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<DietaSummaryDTO>> listarDietasPadroesPorObjetivo(@PathVariable UserGoalType objetivo) {
        return ResponseEntity.ok(dietaService.listarDietasPadroesPorObjetivo(objetivo));
    }

    /**
     * Lista todas as dietas disponíveis para o usuário (padrões + personalizadas).
     */
    @GetMapping
    @Operation(summary = "Listar todas as dietas disponíveis", description = "Retorna dietas padrão e personalizadas do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<DietaSummaryDTO>> listarTodasDisponiveis(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(dietaService.listarTodasDisponiveis(userId(currentUser)));
    }

    /**
     * Lista apenas as dietas personalizadas do usuário.
     */
    @GetMapping("/minhas")
    @Operation(summary = "Listar minhas dietas personalizadas", description = "Retorna apenas as dietas criadas pelo usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<DietaSummaryDTO>> listarMinhasDietas(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(dietaService.listarDietasDoUsuario(userId(currentUser)));
    }

    /**
     * Lista as dietas ativas na rotina do usuário.
     */
    @GetMapping("/ativas")
    @Operation(summary = "Listar dietas ativas na rotina", description = "Retorna as dietas que estão ativas na rotina atual do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<DietaSummaryDTO>> listarDietasAtivas(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(dietaService.listarDietasAtivasDoUsuario(userId(currentUser)));
    }

    /**
     * Busca uma dieta por ID com todos os detalhes.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar dieta por ID", description = "Retorna os detalhes completos de uma dieta específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dieta encontrada"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Dieta não encontrada")
    })
    public ResponseEntity<DietaResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(dietaService.buscarPorId(id));
    }

    /**
     * Cria uma nova dieta personalizada.
     */
    @PostMapping
    @Operation(summary = "Criar dieta personalizada", description = "Cria uma nova dieta customizada")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Dieta criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<DietaResponseDTO> criar(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @Valid @RequestBody CreateDietaDTO dto) {
        DietaResponseDTO dieta = dietaService.criar(userId(currentUser), dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dieta);
    }

    /**
     * Atualiza uma dieta personalizada existente.
     * Funcionalidade PREMIUM.
     */
    @PutMapping("/{id}")
    @RequirePremium
    @Operation(summary = "Atualizar dieta", description = "Atualiza uma dieta personalizada existente. Requer assinatura PREMIUM.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dieta atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou tentativa de editar dieta padrão"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária ou sem permissão"),
        @ApiResponse(responseCode = "404", description = "Dieta não encontrada")
    })
    public ResponseEntity<DietaResponseDTO> atualizar(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @Valid @RequestBody UpdateDietaDTO dto) {
        DietaResponseDTO dieta = dietaService.atualizar(id, userId(currentUser), dto);
        return ResponseEntity.ok(dieta);
    }

    /**
     * Deleta uma dieta personalizada.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar dieta", description = "Deleta uma dieta personalizada")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Dieta deletada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa de deletar dieta padrão"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária ou sem permissão"),
        @ApiResponse(responseCode = "404", description = "Dieta não encontrada")
    })
    public ResponseEntity<Void> deletar(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        dietaService.deletar(id, userId(currentUser));
        return ResponseEntity.noContent().build();
    }

    /**
     * Adiciona uma dieta à rotina do usuário.
     */
    @PostMapping("/{dietaId}/adicionar")
    @Operation(summary = "Adicionar dieta à rotina", description = "Adiciona uma dieta (padrão ou personalizada) à rotina ativa do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dieta adicionada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dieta já está na rotina"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Dieta não encontrada")
    })
    public ResponseEntity<Void> adicionarDietaARotina(
            @PathVariable UUID dietaId,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        dietaService.adicionarDietaAoUsuario(userId(currentUser), dietaId);
        return ResponseEntity.ok().build();
    }

    /**
     * Remove uma dieta da rotina do usuário.
     */
    @DeleteMapping("/{dietaId}/remover")
    @Operation(summary = "Remover dieta da rotina", description = "Remove uma dieta da rotina ativa do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Dieta removida com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dieta não está na rotina"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<Void> removerDietaDaRotina(
            @PathVariable UUID dietaId,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        dietaService.removerDietaDoUsuario(userId(currentUser), dietaId);
        return ResponseEntity.noContent().build();
    }

    private UUID userId(AuthenticatedUser currentUser) {
        if (currentUser == null || currentUser.userId() == null) {
            throw new AccessDeniedException("Usuário não autenticado");
        }
        return currentUser.userId();
    }
}
