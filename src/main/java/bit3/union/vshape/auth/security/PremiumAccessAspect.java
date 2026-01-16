package bit3.union.vshape.auth.security;

import bit3.union.vshape.subscription.service.SubscriptionService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Aspecto responsável por validar acesso a recursos PREMIUM.
 * Verifica se o usuário possui assinatura PREMIUM ativa no banco de dados.
 */
@Aspect
@Component
public class PremiumAccessAspect {

    private final SubscriptionService subscriptionService;

    public PremiumAccessAspect(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    /**
     * Intercepta métodos anotados com @RequirePremium e valida acesso.
     * Permite acesso apenas se o usuário possui assinatura PREMIUM ativa no banco.
     */
    @Around("@annotation(bit3.union.vshape.auth.security.RequirePremium)")
    public Object validatePremiumAccess(ProceedingJoinPoint joinPoint) throws Throwable {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new AccessDeniedException("Usuário não autenticado");
        }

        UUID userId = resolveUserId(authentication.getPrincipal());
        boolean hasActiveSubscription = subscriptionService.hasActivePremiumSubscription(userId);

        if (!hasActiveSubscription) {
            throw new AccessDeniedException("Acesso requer assinatura PREMIUM ativa");
        }

        return joinPoint.proceed();
    }

    private UUID resolveUserId(Object principal) {
        if (principal instanceof AuthenticatedUser authenticatedUser) {
            return authenticatedUser.userId();
        }
        if (principal instanceof String rawUserId) {
            try {
                return UUID.fromString(rawUserId);
            } catch (IllegalArgumentException ex) {
                throw new AccessDeniedException("Usuário não autenticado");
            }
        }
        throw new AccessDeniedException("Usuário não autenticado");
    }
}
