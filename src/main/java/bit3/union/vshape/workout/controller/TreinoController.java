package bit3.union.vshape.workout.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.RequirePremium;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.workout.dto.CreateTreinoDTO;
import bit3.union.vshape.workout.dto.TreinoResponseDTO;
import bit3.union.vshape.workout.dto.TreinoSummaryDTO;
import bit3.union.vshape.workout.dto.UpdateTreinoDTO;
import bit3.union.vshape.workout.service.TreinoService;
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
 * Controller REST para gerenciamento de treinos.
 */
@RestController
@RequestMapping("/api/workout/treinos")
@Tag(name = "Workout - Treinos", description = "Gerenciamento de treinos e rotinas de exercícios")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    /**
     * Lista todos os treinos padrão do sistema.
     */
    @GetMapping("/padroes")
    @Operation(summary = "Listar treinos padrão", description = "Retorna todos os treinos padrão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<TreinoSummaryDTO>> listarTreinosPadroes() {
        return ResponseEntity.ok(treinoService.listarTreinosPadroes());
    }

    /**
     * Lista treinos padrão por objetivo.
     */
    @GetMapping("/padroes/objetivo/{objetivo}")
    @Operation(summary = "Listar treinos padrão por objetivo", description = "Retorna treinos padrão filtrados por objetivo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<TreinoSummaryDTO>> listarTreinosPadroesPorObjetivo(@PathVariable UserGoalType objetivo) {
        return ResponseEntity.ok(treinoService.listarTreinosPadroesPorObjetivo(objetivo));
    }

    /**
     * Lista todos os treinos disponíveis para o usuário (padrões + personalizados).
     */
    @GetMapping
    @Operation(summary = "Listar todos os treinos disponíveis", description = "Retorna treinos padrão e personalizados do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<TreinoSummaryDTO>> listarTodosDisponiveis(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(treinoService.listarTodosDisponiveis(userId(currentUser)));
    }

    /**
     * Lista apenas os treinos personalizados do usuário.
     */
    @GetMapping("/meus")
    @Operation(summary = "Listar meus treinos personalizados", description = "Retorna apenas os treinos criados pelo usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<TreinoSummaryDTO>> listarMeusTreinos(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(treinoService.listarTreinosDoUsuario(userId(currentUser)));
    }

    /**
     * Lista os treinos ativos na rotina do usuário.
     */
    @GetMapping("/ativos")
    @Operation(summary = "Listar treinos ativos na rotina", description = "Retorna os treinos que estão ativos na rotina atual do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<TreinoSummaryDTO>> listarTreinosAtivos(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return ResponseEntity.ok(treinoService.listarTreinosAtivosDoUsuario(userId(currentUser)));
    }

    /**
     * Busca um treino por ID com todos os detalhes.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar treino por ID", description = "Retorna os detalhes completos de um treino específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Treino encontrado"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Treino não encontrado")
    })
    public ResponseEntity<TreinoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(treinoService.buscarPorId(id));
    }

    /**
     * Cria um novo treino personalizado.
     */
    @PostMapping
    @Operation(summary = "Criar treino personalizado", description = "Cria um novo treino customizado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Treino criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<TreinoResponseDTO> criar(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @Valid @RequestBody CreateTreinoDTO dto) {
        TreinoResponseDTO treino = treinoService.criar(userId(currentUser), dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(treino);
    }

    /**
     * Atualiza um treino personalizado existente.
     * Funcionalidade PREMIUM.
     */
    @PutMapping("/{id}")
    @RequirePremium
    @Operation(summary = "Atualizar treino", description = "Atualiza um treino personalizado existente. Requer assinatura PREMIUM.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Treino atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou tentativa de editar treino padrão"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária ou sem permissão"),
        @ApiResponse(responseCode = "404", description = "Treino não encontrado")
    })
    public ResponseEntity<TreinoResponseDTO> atualizar(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @Valid @RequestBody UpdateTreinoDTO dto) {
        TreinoResponseDTO treino = treinoService.atualizar(id, userId(currentUser), dto);
        return ResponseEntity.ok(treino);
    }

    /**
     * Deleta um treino personalizado.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar treino", description = "Deleta um treino personalizado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Treino deletado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa de deletar treino padrão"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária ou sem permissão"),
        @ApiResponse(responseCode = "404", description = "Treino não encontrado")
    })
    public ResponseEntity<Void> deletar(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        treinoService.deletar(id, userId(currentUser));
        return ResponseEntity.noContent().build();
    }

    /**
     * Adiciona um treino à rotina do usuário.
     */
    @PostMapping("/{treinoId}/adicionar")
    @Operation(summary = "Adicionar treino à rotina", description = "Adiciona um treino (padrão ou personalizado) à rotina ativa do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Treino adicionado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Treino já está na rotina"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Treino não encontrado")
    })
    public ResponseEntity<Void> adicionarTreinoARotina(
            @PathVariable UUID treinoId,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        treinoService.adicionarTreinoAoUsuario(userId(currentUser), treinoId);
        return ResponseEntity.ok().build();
    }

    /**
     * Remove um treino da rotina do usuário.
     */
    @DeleteMapping("/{treinoId}/remover")
    @Operation(summary = "Remover treino da rotina", description = "Remove um treino da rotina ativa do usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Treino removido com sucesso"),
        @ApiResponse(responseCode = "400", description = "Treino não está na rotina"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<Void> removerTreinoDaRotina(
            @PathVariable UUID treinoId,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        treinoService.removerTreinoDoUsuario(userId(currentUser), treinoId);
        return ResponseEntity.noContent().build();
    }

    private UUID userId(AuthenticatedUser currentUser) {
        if (currentUser == null || currentUser.userId() == null) {
            throw new AccessDeniedException("Usuário não autenticado");
        }
        return currentUser.userId();
    }
}
