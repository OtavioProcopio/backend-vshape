package bit3.union.vshape.auth.security;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotação que marca métodos ou classes que requerem assinatura PREMIUM ativa.
 * A validação é feita pelo PremiumAccessAspect, que verifica a existência de
 * assinatura PREMIUM ativa no banco de dados (única fonte de verdade).
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequirePremium {
}
