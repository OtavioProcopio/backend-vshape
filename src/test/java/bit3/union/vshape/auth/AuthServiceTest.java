package bit3.union.vshape.auth;

import bit3.union.vshape.auth.dto.LoginRequestDTO;
import bit3.union.vshape.auth.dto.LoginResponseDTO;
import bit3.union.vshape.auth.service.AuthService;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(userRepository, passwordEncoder, jwtService);
    }

    @Test
    void login_ShouldReturnToken_WhenCredentialsAreValid() {
        // Arrange
        String email = "test@example.com";
        String password = "password";
        String encodedPassword = "encodedPassword";
        UUID userId = UUID.randomUUID();
        String token = "jwt-token";

        User user = new User(email, encodedPassword);
        user.setId(userId);
        user.setAtivo(true);

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password, encodedPassword)).thenReturn(true);
        when(jwtService.generateToken(userId, email)).thenReturn(token);
        when(jwtService.getExpirationTime()).thenReturn(3600000L);

        LoginRequestDTO request = new LoginRequestDTO(email, password);

        // Act
        LoginResponseDTO response = authService.login(request);

        // Assert
        assertNotNull(response);
        assertEquals(token, response.token());
    }

    @Test
    void login_ShouldThrowException_WhenUserNotFound() {
        // Arrange
        String email = "test@example.com";
        String password = "password";

        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        LoginRequestDTO request = new LoginRequestDTO(email, password);

        // Act & Assert
        assertThrows(BadCredentialsException.class, () -> authService.login(request));
    }

    @Test
    void login_ShouldThrowException_WhenPasswordIsInvalid() {
        // Arrange
        String email = "test@example.com";
        String password = "password";
        String encodedPassword = "encodedPassword";

        User user = new User(email, encodedPassword);

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password, encodedPassword)).thenReturn(false);

        LoginRequestDTO request = new LoginRequestDTO(email, password);

        // Act & Assert
        assertThrows(BadCredentialsException.class, () -> authService.login(request));
    }

    @Test
    void login_ShouldThrowException_WhenUserIsInactive() {
        // Arrange
        String email = "test@example.com";
        String password = "password";
        String encodedPassword = "encodedPassword";

        User user = new User(email, encodedPassword);
        user.setAtivo(false);

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password, encodedPassword)).thenReturn(true);

        LoginRequestDTO request = new LoginRequestDTO(email, password);

        // Act & Assert
        assertThrows(BadCredentialsException.class, () -> authService.login(request));
    }
}
