package bit3.union.vshape.auth.service;

import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.shared.service.EmailService;
import bit3.union.vshape.user.domain.PasswordResetToken;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.PasswordResetTokenRepository;
import bit3.union.vshape.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PasswordRecoveryService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public PasswordRecoveryService(UserRepository userRepository,
                                   PasswordResetTokenRepository tokenRepository,
                                   PasswordEncoder passwordEncoder,
                                   EmailService emailService) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Transactional
    public void generateResetToken(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = new PasswordResetToken(user, token, LocalDateTime.now().plusHours(2));
        tokenRepository.save(resetToken);

        String body = "Olá " + (user.getNome() != null ? user.getNome() : "usuário") + ",\n\n" +
            "Recebemos uma solicitação para redefinir sua senha no VShape.\n" +
            "Use o token abaixo nas próximas 2 horas:\n\n" +
            token + "\n\n" +
            "Se não foi você, ignore este e-mail.";

        emailService.send(email, "VShape - Recuperação de senha", body);
    }

    @Transactional
    public void resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = tokenRepository.findByTokenAndUsedFalse(token)
            .orElseThrow(() -> new IllegalArgumentException("Token inválido"));

        if (resetToken.isExpired()) {
            throw new IllegalArgumentException("Token expirado");
        }

        User user = resetToken.getUser();
        user.setSenha(passwordEncoder.encode(newPassword));
        resetToken.markAsUsed();

        userRepository.save(user);
        tokenRepository.save(resetToken);
    }
}
