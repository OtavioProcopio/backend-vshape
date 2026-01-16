package bit3.union.vshape.ai.service;

import bit3.union.vshape.user.domain.UserBodyRecord;
import bit3.union.vshape.user.domain.UserGoal;
import bit3.union.vshape.user.domain.UserProfile;
import bit3.union.vshape.user.repository.UserBodyRecordRepository;
import bit3.union.vshape.user.repository.UserGoalRepository;
import bit3.union.vshape.user.repository.UserProfileRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Serviço responsável por gerar relatórios de IA baseados nos dados do usuário.
 */
@Service
public class AiReportService {

    private final GeminiClient geminiClient;
    private final UserProfileRepository userProfileRepository;
    private final UserGoalRepository userGoalRepository;
    private final UserBodyRecordRepository userBodyRecordRepository;

    public AiReportService(
            GeminiClient geminiClient,
            UserProfileRepository userProfileRepository,
            UserGoalRepository userGoalRepository,
            UserBodyRecordRepository userBodyRecordRepository) {
        this.geminiClient = geminiClient;
        this.userProfileRepository = userProfileRepository;
        this.userGoalRepository = userGoalRepository;
        this.userBodyRecordRepository = userBodyRecordRepository;
    }

    /**
     * Gera relatório diário personalizado para o usuário.
     *
     * @param userId ID do usuário
     * @return relatório em texto
     */
    public String generateDailyReport(UUID userId) {
        String prompt = buildPrompt(userId, "daily");
        return geminiClient.generateContent(prompt);
    }

    /**
     * Gera relatório semanal personalizado para o usuário.
     *
     * @param userId ID do usuário
     * @return relatório em texto
     */
    public String generateWeeklyReport(UUID userId) {
        String prompt = buildPrompt(userId, "weekly");
        return geminiClient.generateContent(prompt);
    }

    /**
     * Constrói o prompt com dados do usuário para enviar à IA.
     */
    private String buildPrompt(UUID userId, String reportType) {
        StringBuilder prompt = new StringBuilder();

        // Tipo de relatório
        if ("weekly".equals(reportType)) {
            prompt.append("Você é um personal trainer especializado. Gere um relatório SEMANAL de progresso detalhado.\n\n");
        } else {
            prompt.append("Você é um personal trainer especializado. Gere uma DICA DIÁRIA personalizada.\n\n");
        }

        // Dados do perfil
        Optional<UserProfile> profileOpt = userProfileRepository.findByUsuarioId(userId);
        if (profileOpt.isPresent()) {
            UserProfile profile = profileOpt.get();
            int age = Period.between(profile.getDataNascimento(), LocalDate.now()).getYears();
            prompt.append("PERFIL DO USUÁRIO:\n");
            prompt.append("- Nome: ").append(profile.getNome()).append("\n");
            prompt.append("- Idade: ").append(age).append(" anos\n");
            prompt.append("- Sexo: ").append(profile.getSexoBiologico()).append("\n");
            prompt.append("- Altura: ").append(profile.getAlturaCm()).append(" cm\n\n");
        }

        // Objetivo ativo
        Optional<UserGoal> goalOpt = userGoalRepository.findByUsuarioIdAndAtivoTrue(userId);
        if (goalOpt.isPresent()) {
            UserGoal goal = goalOpt.get();
            prompt.append("OBJETIVO ATUAL:\n");
            prompt.append("- Tipo: ").append(goal.getTipo()).append("\n");
            if (goal.getDescricao() != null && !goal.getDescricao().isBlank()) {
                prompt.append("- Descrição: ").append(goal.getDescricao()).append("\n");
            }
            prompt.append("\n");
        }

        // Histórico corporal (últimos 5 registros)
        List<UserBodyRecord> records = userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId);
        if (!records.isEmpty()) {
            prompt.append("HISTÓRICO CORPORAL (últimos registros):\n");
            records.stream().limit(5).forEach(record -> {
                prompt.append("- ").append(record.getDataRegistro().toLocalDate());
                prompt.append(": Peso ").append(record.getPesoKg()).append(" kg");
                if (record.getCinturaCm() != null) {
                    prompt.append(", Cintura ").append(record.getCinturaCm()).append(" cm");
                }
                prompt.append("\n");
            });
            prompt.append("\n");
        }

        // Instruções finais
        if ("weekly".equals(reportType)) {
            prompt.append("Com base nesses dados, gere um relatório semanal completo incluindo:\n");
            prompt.append("1. Análise do progresso\n");
            prompt.append("2. Pontos positivos\n");
            prompt.append("3. Pontos de atenção\n");
            prompt.append("4. Recomendações para a próxima semana\n");
        } else {
            prompt.append("Com base nesses dados, gere uma dica diária personalizada e motivadora.\n");
            prompt.append("Seja específico e prático.\n");
        }

        return prompt.toString();
    }
}
