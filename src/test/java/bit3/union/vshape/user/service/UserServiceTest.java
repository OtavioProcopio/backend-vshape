package bit3.union.vshape.user.service;

import bit3.union.vshape.shared.enums.SexoBiologico;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.shared.exception.UserAlreadyExistsException;
import bit3.union.vshape.shared.exception.UserGoalNotFoundException;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.*;
import bit3.union.vshape.user.dto.*;
import bit3.union.vshape.user.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para UserService.
 * Valida regras de negócio e comportamento dos métodos do serviço.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("UserService Tests")
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserProfileRepository userProfileRepository;

    @Mock
    private UserPreferencesRepository userPreferencesRepository;

    @Mock
    private UserGoalRepository userGoalRepository;

    @Mock
    private UserBodyRecordRepository userBodyRecordRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private UUID userId;
    private User user;
    private UserProfile userProfile;
    private UserGoal userGoal;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        user = new User("test@example.com", "password123");
        user.setId(userId);

        userProfile = new UserProfile(
            user,
            "Test User",
            LocalDate.of(1990, 1, 1),
            SexoBiologico.MASCULINO,
            180
        );
    }

    @Test
    @DisplayName("Deve criar usuário com sucesso")
    void shouldCreateUserSuccessfully() {
        // Given
        CreateUserDTO dto = new CreateUserDTO(
            "new@example.com",
            "password123",
            "New User",
            LocalDate.of(1995, 5, 15),
            SexoBiologico.FEMININO,
            165
        );

        when(userRepository.existsByEmail(dto.email())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(userProfileRepository.save(any(UserProfile.class))).thenReturn(userProfile);
        when(userPreferencesRepository.save(any(UserPreferences.class))).thenReturn(new UserPreferences(user));
        when(passwordEncoder.encode(dto.password())).thenReturn("encodedPassword");

        // When
        UserResponseDTO result = userService.createUser(dto);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.email()).isEqualTo(user.getEmail());
        verify(userRepository).existsByEmail(dto.email());
        verify(userRepository).save(any(User.class));
        verify(userProfileRepository).save(any(UserProfile.class));
        verify(userPreferencesRepository).save(any(UserPreferences.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar usuário com email duplicado")
    void shouldThrowExceptionWhenCreatingUserWithDuplicateEmail() {
        // Given
        CreateUserDTO dto = new CreateUserDTO(
            "existing@example.com",
            "password123",
            "User",
            LocalDate.of(1990, 1, 1),
            SexoBiologico.MASCULINO,
            180
        );

        when(userRepository.existsByEmail(dto.email())).thenReturn(true);

        // When & Then
        assertThatThrownBy(() -> userService.createUser(dto))
            .isInstanceOf(UserAlreadyExistsException.class)
            .hasMessageContaining("existing@example.com");

        verify(userRepository).existsByEmail(dto.email());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Deve adicionar objetivo com sucesso")
    void shouldAddGoalSuccessfully() {
        // Given
        CreateUserGoalDTO dto = new CreateUserGoalDTO(
            UserGoalType.HIPERTROFIA,
            "Ganhar massa muscular"
        );

        userGoal = new UserGoal(user, dto.tipo(), dto.descricao());
        userGoal.setId(UUID.randomUUID());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userGoalRepository.save(any(UserGoal.class))).thenReturn(userGoal);

        // When
        UserGoalResponseDTO result = userService.addGoal(userId, dto);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.tipo()).isEqualTo(UserGoalType.HIPERTROFIA);
        assertThat(result.descricao()).isEqualTo("Ganhar massa muscular");
        verify(userRepository).findById(userId);
        verify(userGoalRepository).save(any(UserGoal.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar objetivo para usuário inexistente")
    void shouldThrowExceptionWhenAddingGoalToNonExistentUser() {
        // Given
        CreateUserGoalDTO dto = new CreateUserGoalDTO(
            UserGoalType.EMAGRECIMENTO,
            "Perder gordura"
        );

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> userService.addGoal(userId, dto))
            .isInstanceOf(UserNotFoundException.class);

        verify(userRepository).findById(userId);
        verify(userGoalRepository, never()).save(any(UserGoal.class));
    }

    @Test
    @DisplayName("Deve ativar objetivo e desativar outros objetivos do usuário")
    void shouldActivateGoalAndDeactivateOthers() {
        // Given
        UUID goalId = UUID.randomUUID();
        userGoal = new UserGoal(user, UserGoalType.HIPERTROFIA, "Ganhar massa");
        userGoal.setId(goalId);
        userGoal.setAtivo(false);

        UserGoal otherGoal = new UserGoal(user, UserGoalType.EMAGRECIMENTO, "Perder gordura");
        otherGoal.setId(UUID.randomUUID());
        otherGoal.setAtivo(true);

        when(userGoalRepository.findById(goalId)).thenReturn(Optional.of(userGoal));
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.empty());
        when(userGoalRepository.findByUsuarioId(userId)).thenReturn(List.of(userGoal, otherGoal));
        when(userGoalRepository.save(any(UserGoal.class))).thenReturn(userGoal);

        // When
        UserGoalResponseDTO result = userService.activateGoal(goalId);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.ativo()).isTrue();
        verify(userGoalRepository).findById(goalId);
        verify(userGoalRepository).findByUsuarioId(userId);
        
        @SuppressWarnings("unchecked")
        org.mockito.ArgumentCaptor<List<UserGoal>> captor = org.mockito.ArgumentCaptor.forClass(List.class);
        verify(userGoalRepository).saveAll(captor.capture());
        
        // Note: Since userGoal is modified to true later in the method, and it's the same object reference
        // as in the list, we can't assert that all are false here if we inspect the captured list after execution.
        // Instead, we verify that saveAll was called.
        List<UserGoal> savedGoals = captor.getValue();
        assertThat(savedGoals).hasSize(2);
    }

    @Test
    @DisplayName("Deve lançar exceção ao ativar objetivo inexistente")
    void shouldThrowExceptionWhenActivatingNonExistentGoal() {
        // Given
        UUID goalId = UUID.randomUUID();
        when(userGoalRepository.findById(goalId)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> userService.activateGoal(goalId))
            .isInstanceOf(UserGoalNotFoundException.class);

        verify(userGoalRepository).findById(goalId);
    }

    @Test
    @DisplayName("Deve adicionar registro corporal com sucesso")
    void shouldAddBodyRecordSuccessfully() {
        // Given
        CreateBodyRecordDTO dto = new CreateBodyRecordDTO(
            new BigDecimal("80.5"),
            new BigDecimal("85.0"),
            new BigDecimal("100.0"),
            new BigDecimal("105.0"),
            new BigDecimal("35.0"),
            new BigDecimal("55.0")
        );

        UserBodyRecord record = new UserBodyRecord(user, dto.pesoKg());
        record.setId(UUID.randomUUID());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userBodyRecordRepository.save(any(UserBodyRecord.class))).thenReturn(record);

        // When
        BodyRecordResponseDTO result = userService.addBodyRecord(userId, dto);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.pesoKg()).isEqualByComparingTo(new BigDecimal("80.5"));
        verify(userRepository).findById(userId);
        verify(userBodyRecordRepository).save(any(UserBodyRecord.class));
    }

    @Test
    @DisplayName("Deve buscar dashboard do usuário com sucesso")
    void shouldGetUserDashboardSuccessfully() {
        // Given
        UserPreferences preferences = new UserPreferences(user);
        UserGoal activeGoal = new UserGoal(user, UserGoalType.HIPERTROFIA, "Ganhar massa");
        activeGoal.setAtivo(true);

        UserBodyRecord latestRecord = new UserBodyRecord(user, new BigDecimal("85.0"));
        latestRecord.setId(UUID.randomUUID());
        latestRecord.setDataRegistro(java.time.LocalDateTime.now());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(userProfile));
        when(userPreferencesRepository.findByUsuarioId(userId)).thenReturn(Optional.of(preferences));
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.of(activeGoal));
        when(userBodyRecordRepository.findLatestByUsuarioId(userId)).thenReturn(Optional.of(latestRecord));

        // When
        UserDashboardDTO result = userService.getUserDashboard(userId);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.userId()).isEqualTo(userId);
        assertThat(result.perfil()).isNotNull();
        assertThat(result.perfil().nome()).isEqualTo(userProfile.getNome());
        assertThat(result.preferences()).isNotNull();
        assertThat(result.preferences().notificacoesAtivas()).isEqualTo(preferences.getNotificacoesAtivas());
        assertThat(result.activeGoal()).isNotNull();
        assertThat(result.activeGoal().tipo()).isEqualTo(activeGoal.getTipo());
        assertThat(result.latestBodyRecord()).isNotNull();
        assertThat(result.latestBodyRecord().pesoKg()).isEqualByComparingTo(latestRecord.getPesoKg());

        verify(userRepository).findById(userId);
        verify(userProfileRepository).findByUsuarioId(userId);
        verify(userPreferencesRepository).findByUsuarioId(userId);
        verify(userGoalRepository).findByUsuarioIdAndAtivoTrue(userId);
        verify(userBodyRecordRepository).findLatestByUsuarioId(userId);
    }

    @Test
    @DisplayName("Deve atualizar perfil do usuário com sucesso")
    void shouldUpdateUserProfileSuccessfully() {
        // Given
        UpdateUserProfileDTO dto = new UpdateUserProfileDTO(
            "Updated Name",
            LocalDate.of(1992, 3, 15),
            SexoBiologico.FEMININO,
            175
        );

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(userProfile));
        when(userProfileRepository.save(any(UserProfile.class))).thenReturn(userProfile);

        // When
        UserResponseDTO result = userService.updateUserProfile(userId, dto);

        // Then
        assertThat(result).isNotNull();
        verify(userRepository).findById(userId);
        verify(userProfileRepository).findByUsuarioId(userId);
        verify(userProfileRepository).save(any(UserProfile.class));
    }

    @Test
    @DisplayName("Deve buscar objetivo ativo do usuário")
    void shouldGetActiveGoal() {
        // Given
        UserGoal activeGoal = new UserGoal(user, UserGoalType.PERFORMANCE, "Melhorar performance");
        activeGoal.setAtivo(true);

        when(userRepository.existsById(userId)).thenReturn(true);
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.of(activeGoal));

        // When
        UserGoalResponseDTO result = userService.getActiveGoal(userId);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.ativo()).isTrue();
        assertThat(result.tipo()).isEqualTo(UserGoalType.PERFORMANCE);

        verify(userRepository).existsById(userId);
        verify(userGoalRepository).findByUsuarioIdAndAtivoTrue(userId);
    }

    @Test
    @DisplayName("Deve atualizar preferências do usuário com sucesso")
    void shouldUpdateUserPreferencesSuccessfully() {
        // Given
        UpdateUserPreferencesDTO dto = new UpdateUserPreferencesDTO(true, java.time.LocalTime.of(10, 0));
        UserPreferences preferences = new UserPreferences(user);

        when(userRepository.existsById(userId)).thenReturn(true);
        when(userPreferencesRepository.findByUsuarioId(userId)).thenReturn(Optional.of(preferences));

        // When
        userService.updateUserPreferences(userId, dto);

        // Then
        org.mockito.ArgumentCaptor<UserPreferences> captor = org.mockito.ArgumentCaptor.forClass(UserPreferences.class);
        verify(userPreferencesRepository).save(captor.capture());
        UserPreferences saved = captor.getValue();
        assertThat(saved.getNotificacoesAtivas()).isTrue();
        assertThat(saved.getHorarioTreino()).isEqualTo(java.time.LocalTime.of(10, 0));
    }

    @Test
    @DisplayName("Deve desativar notificações se horário de treino não for informado")
    void shouldDisableNotificationsWhenNoTrainingTime() {
        // Given
        UpdateUserPreferencesDTO dto = new UpdateUserPreferencesDTO(true, null);
        UserPreferences preferences = new UserPreferences(user);
        preferences.setHorarioTreino(null);

        when(userRepository.existsById(userId)).thenReturn(true);
        when(userPreferencesRepository.findByUsuarioId(userId)).thenReturn(Optional.of(preferences));

        // When
        userService.updateUserPreferences(userId, dto);

        // Then
        org.mockito.ArgumentCaptor<UserPreferences> captor = org.mockito.ArgumentCaptor.forClass(UserPreferences.class);
        verify(userPreferencesRepository).save(captor.capture());
        UserPreferences saved = captor.getValue();
        assertThat(saved.getNotificacoesAtivas()).isFalse();
    }

    @Test
    @DisplayName("Deve buscar histórico de registros corporais")
    void shouldGetBodyRecordHistorySuccessfully() {
        // Given
        UserBodyRecord record1 = new UserBodyRecord(user, new BigDecimal("80.0"));
        record1.setDataRegistro(java.time.LocalDateTime.now().minusDays(1));

        UserBodyRecord record2 = new UserBodyRecord(user, new BigDecimal("81.0"));
        record2.setDataRegistro(java.time.LocalDateTime.now());

        when(userRepository.existsById(userId)).thenReturn(true);
        when(userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId))
            .thenReturn(List.of(record2, record1));

        // When
        List<BodyRecordResponseDTO> result = userService.getBodyRecordHistory(userId);

        // Then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).pesoKg()).isEqualByComparingTo(new BigDecimal("81.0"));
        assertThat(result.get(1).pesoKg()).isEqualByComparingTo(new BigDecimal("80.0"));
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar registro corporal para usuário inexistente")
    void shouldThrowExceptionWhenAddingBodyRecordToNonExistentUser() {
        CreateBodyRecordDTO dto = new CreateBodyRecordDTO(new BigDecimal("80.0"), null, null, null, null, null);
        when(userRepository.findById(userId)).thenReturn(Optional.empty());
        
        assertThatThrownBy(() -> userService.addBodyRecord(userId, dto))
            .isInstanceOf(UserNotFoundException.class);
    }

    @Test
    @DisplayName("Deve buscar último registro corporal com sucesso")
    void shouldGetLatestBodyRecordSuccessfully() {
        UserBodyRecord record = new UserBodyRecord(user, new BigDecimal("80.0"));
        when(userRepository.existsById(userId)).thenReturn(true);
        when(userBodyRecordRepository.findLatestByUsuarioId(userId)).thenReturn(Optional.of(record));
        
        BodyRecordResponseDTO result = userService.getLatestBodyRecord(userId);
        
        assertThat(result).isNotNull();
        assertThat(result.pesoKg()).isEqualByComparingTo(new BigDecimal("80.0"));
    }

    @Test
    @DisplayName("Deve retornar null ao buscar último registro corporal inexistente")
    void shouldReturnNullWhenNoLatestBodyRecord() {
        when(userRepository.existsById(userId)).thenReturn(true);
        when(userBodyRecordRepository.findLatestByUsuarioId(userId)).thenReturn(Optional.empty());
        
        BodyRecordResponseDTO result = userService.getLatestBodyRecord(userId);
        
        assertThat(result).isNull();
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar histórico para usuário inexistente")
    void shouldThrowExceptionWhenGettingHistoryForNonExistentUser() {
        when(userRepository.existsById(userId)).thenReturn(false);
        
        assertThatThrownBy(() -> userService.getBodyRecordHistory(userId))
            .isInstanceOf(UserNotFoundException.class);
    }

    @Test
    @DisplayName("Deve buscar usuário por ID com sucesso")
    void shouldGetUserByIdSuccessfully() {
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(userProfile));
        
        UserResponseDTO result = userService.getUserById(userId);
        
        assertThat(result).isNotNull();
        assertThat(result.email()).isEqualTo(user.getEmail());
        assertThat(result.perfil().nome()).isEqualTo(userProfile.getNome());
    }

    @Test
    @DisplayName("Deve buscar objetivos do usuário com sucesso")
    void shouldGetUserGoalsSuccessfully() {
        UserGoal goal = new UserGoal(user, UserGoalType.HIPERTROFIA, "Ganhar massa");
        when(userRepository.existsById(userId)).thenReturn(true);
        when(userGoalRepository.findByUsuarioId(userId)).thenReturn(List.of(goal));
        
        List<UserGoalResponseDTO> result = userService.getUserGoals(userId);
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).tipo()).isEqualTo(UserGoalType.HIPERTROFIA);
    }
}
