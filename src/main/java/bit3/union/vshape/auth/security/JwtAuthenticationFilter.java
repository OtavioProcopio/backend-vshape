package bit3.union.vshape.auth.security;

import bit3.union.vshape.auth.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            final String authHeader = request.getHeader("Authorization");
            final String jwt;
            final String userId;

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            jwt = authHeader.substring(7);
            
            if (jwtService.isTokenValid(jwt)) {
                userId = jwtService.extractUserId(jwt);

                if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    try {
                        UUID userUuid = UUID.fromString(userId);
                        AuthenticatedUser authenticatedUser = new AuthenticatedUser(userUuid, jwtService.extractEmail(jwt));

                        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                                authenticatedUser,
                                null,
                                Collections.emptyList()
                        );
                    
                        // Add extra details
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    } catch (IllegalArgumentException ignored) {
                        // Ignora tokens com UUID inválido para evitar quebrar a requisição
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("JwtAuthenticationFilter error: " + e.getMessage());
            e.printStackTrace();
        }
        
        filterChain.doFilter(request, response);
    }
}
