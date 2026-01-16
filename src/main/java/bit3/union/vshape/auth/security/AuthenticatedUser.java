package bit3.union.vshape.auth.security;

import java.io.Serial;
import java.io.Serializable;
import java.security.Principal;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa o usuário autenticado presente no contexto de segurança.
 * Mantém o identificador e o e-mail extraídos do JWT para evitar casting manual.
 */
public record AuthenticatedUser(UUID userId, String email) implements Principal, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public AuthenticatedUser {
        Objects.requireNonNull(userId, "userId é obrigatório");
    }

    @Override
    public String getName() {
        return userId.toString();
    }
}
