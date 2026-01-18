package bit3.union.vshape.shared.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@Tag(name = "Health", description = "Monitoramento do estado da aplicação")
public class HealthController {

    @GetMapping
    @Operation(summary = "Verifica a saúde da aplicação", description = "Retorna o status atual da API e o timestamp.")
    @ApiResponse(responseCode = "200", description = "Aplicação está online")
    public ResponseEntity<Map<String, Object>> check() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "timestamp", LocalDateTime.now().toString(),
            "service", "Vshape API"
        ));
    }
}
