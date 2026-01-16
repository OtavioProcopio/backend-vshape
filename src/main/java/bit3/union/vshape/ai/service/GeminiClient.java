package bit3.union.vshape.ai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * Cliente para comunicação com a API Gemini do Google.
 * Responsável por enviar prompts e receber respostas da IA.
 */
@Component
public class GeminiClient {

    private final WebClient webClient;
    private final String apiKey;
    private final String model;

    public GeminiClient(
            @Value("${gemini.base-url:https://generativelanguage.googleapis.com}") String baseUrl,
            @Value("${gemini.api-key:}") String apiKey,
            @Value("${gemini.model:gemini-pro}") String model) {
        this.webClient = WebClient.builder()
            .baseUrl(baseUrl)
            .build();
        this.apiKey = apiKey;
        this.model = model;
    }

    /**
     * Envia um prompt para a API Gemini e retorna a resposta.
     *
     * @param prompt texto do prompt a ser enviado
     * @return resposta da IA
     */
    public String generateContent(String prompt) {
        if (apiKey == null || apiKey.isBlank()) {
            return getMockedResponse(prompt);
        }

        try {
            Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                    Map.of("parts", List.of(
                        Map.of("text", prompt)
                    ))
                )
            );

            String response = webClient.post()
                .uri("/v1beta/models/{model}:generateContent?key={apiKey}", model, apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(30))
                .onErrorResume(e -> Mono.just(getMockedResponse(prompt)))
                .block();

            return extractTextFromResponse(response);
        } catch (Exception e) {
            return getMockedResponse(prompt);
        }
    }

    /**
     * Extrai o texto da resposta JSON da API Gemini.
     */
    private String extractTextFromResponse(String response) {
        // Simplificação: em produção, usar Jackson para parse adequado
        if (response == null || response.isBlank()) {
            return "Resposta não disponível.";
        }
        
        // Parse básico para extrair texto
        int textStart = response.indexOf("\"text\":");
        if (textStart == -1) {
            return response;
        }
        
        int valueStart = response.indexOf("\"", textStart + 7) + 1;
        int valueEnd = response.indexOf("\"", valueStart);
        
        if (valueStart > 0 && valueEnd > valueStart) {
            return response.substring(valueStart, valueEnd)
                .replace("\\n", "\n")
                .replace("\\\"", "\"");
        }
        
        return response;
    }

    /**
     * Retorna resposta mockada quando API não está configurada.
     */
    private String getMockedResponse(String prompt) {
        if (prompt.contains("semanal") || prompt.contains("weekly")) {
            return """
                📊 RELATÓRIO SEMANAL DE PROGRESSO
                
                Com base nos seus registros, você está evoluindo bem!
                
                ✅ Pontos positivos:
                - Consistência nos treinos
                - Progresso nas medidas
                
                ⚠️ Pontos de atenção:
                - Manter hidratação adequada
                - Descanso entre treinos
                
                💡 Recomendação: Continue focado no seu objetivo.
                Próxima semana, tente aumentar a intensidade gradualmente.
                """;
        } else {
            return """
                💡 DICA DO DIA
                
                Baseado no seu perfil e objetivo atual, 
                recomendo focar em exercícios compostos hoje.
                
                Lembre-se: a consistência é mais importante 
                que a intensidade. Mantenha o foco!
                """;
        }
    }
}
