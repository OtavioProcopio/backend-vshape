package bit3.union.vshape.auth.controller;

import bit3.union.vshape.auth.dto.LoginRequestDTO;
import bit3.union.vshape.auth.dto.LoginResponseDTO;
import bit3.union.vshape.auth.service.AuthService;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@Import(SecurityConfig.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private JwtService jwtService;

    @Test
    void login_ShouldReturnToken_WhenCredentialsAreValid() throws Exception {
        // Arrange
        String token = "jwt-token";
        long expiresAt = System.currentTimeMillis() + 3600000;
        LoginResponseDTO responseDTO = new LoginResponseDTO(token, expiresAt);

        when(authService.login(any(LoginRequestDTO.class))).thenReturn(responseDTO);

        String requestBody = """
                {
                    "email": "test@example.com",
                    "password": "password"
                }
                """;

        // Act & Assert
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value(token))
                .andExpect(jsonPath("$.expiresAt").value(expiresAt));
    }

    @Test
    void login_ShouldReturn403_WhenCredentialsAreInvalid() throws Exception {
        // Arrange
        when(authService.login(any(LoginRequestDTO.class)))
                .thenThrow(new BadCredentialsException("Invalid email or password"));

        String requestBody = """
                {
                    "email": "test@example.com",
                    "password": "wrong-password"
                }
                """;

        // Act & Assert
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }
}
