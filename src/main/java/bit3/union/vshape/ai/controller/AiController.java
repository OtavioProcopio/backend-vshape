package bit3.union.vshape.ai.controller;

import bit3.union.vshape.ai.dto.AiReportResponseDTO;
import bit3.union.vshape.ai.service.AiReportService;
import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.RequirePremium;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Controller REST para funcionalidades de IA premium.
 */
@RestController
@RequestMapping("/api/ai")
@Tag(name = "AI", description = "Funcionalidades de IA (requer assinatura PREMIUM)")
public class AiController {

    private final AiReportService aiReportService;

    public AiController(AiReportService aiReportService) {
        this.aiReportService = aiReportService;
    }

    /**
     * Retorna uma dica diária gerada por IA.
     */
    @GetMapping("/daily-tip")
    @RequirePremium
    @Operation(summary = "Obter dica diária", description = "Retorna uma dica diária personalizada gerada por IA. Requer assinatura PREMIUM.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dica gerada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária")
    })
    public ResponseEntity<String> getDailyTip(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        String report = aiReportService.generateDailyReport(userId(currentUser));
        return ResponseEntity.ok(report);
    }

    /**
     * Retorna relatório diário completo gerado por IA.
     */
    @GetMapping("/report/daily")
    @RequirePremium
    @Operation(summary = "Obter relatório diário", description = "Retorna um relatório diário personalizado baseado nos dados do usuário. Requer assinatura PREMIUM.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária")
    })
    public ResponseEntity<AiReportResponseDTO> getDailyReport(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        String report = aiReportService.generateDailyReport(userId(currentUser));
        return ResponseEntity.ok(new AiReportResponseDTO(report, "DAILY"));
    }

    /**
     * Retorna relatório semanal completo gerado por IA.
     */
    @GetMapping("/report/weekly")
    @RequirePremium
    @Operation(summary = "Obter relatório semanal", description = "Retorna um relatório semanal de progresso baseado nos dados do usuário. Requer assinatura PREMIUM.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "403", description = "Assinatura PREMIUM necessária")
    })
    public ResponseEntity<AiReportResponseDTO> getWeeklyReport(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        String report = aiReportService.generateWeeklyReport(userId(currentUser));
        return ResponseEntity.ok(new AiReportResponseDTO(report, "WEEKLY"));
    }

    private UUID userId(AuthenticatedUser currentUser) {
        if (currentUser == null || currentUser.userId() == null) {
            throw new AccessDeniedException("Usuário não autenticado");
        }
        return currentUser.userId();
    }
}
