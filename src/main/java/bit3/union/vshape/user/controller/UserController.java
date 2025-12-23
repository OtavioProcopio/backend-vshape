package bit3.union.vshape.user.controller;

import bit3.union.vshape.user.dto.*;
import bit3.union.vshape.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controller REST responsável por expor endpoints relacionados ao domínio de usuários.
 * Gerencia operações de CRUD de usuários, perfis, preferências, objetivos e registros corporais.
 */
@RestController
@RequestMapping("/api/users")
@Tag(name = "User", description = "Gerenciamento de usuários, perfis, objetivos e registros corporais")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Cria um novo usuário com perfil e preferências padrão.
     *
     * @param dto dados de cadastro do usuário
     * @return UserResponseDTO com dados do usuário criado
     */
    @PostMapping
    @Operation(summary = "Criar novo usuário", description = "Cria um novo usuário com perfil completo e preferências padrão")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou email já existente")
    })
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody CreateUserDTO dto) {
        UserResponseDTO user = userService.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    /**
     * Busca usuário por ID.
     *
     * @param id identificador do usuário
     * @return UserResponseDTO com dados do usuário
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID", description = "Retorna os dados básicos do usuário e seu perfil")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable UUID id) {
        UserResponseDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    /**
     * Busca o dashboard agregado do usuário.
     * Retorna perfil, preferências, objetivo ativo e último registro corporal.
     *
     * @param id identificador do usuário
     * @return UserDashboardDTO com todas as informações agregadas
     */
    @GetMapping("/{id}/dashboard")
    @Operation(summary = "Buscar dashboard do usuário", 
               description = "Retorna visão agregada: perfil, preferências, objetivo ativo e último registro corporal")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Dashboard carregado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UserDashboardDTO> getUserDashboard(@PathVariable UUID id) {
        UserDashboardDTO dashboard = userService.getUserDashboard(id);
        return ResponseEntity.ok(dashboard);
    }

    /**
     * Atualiza o perfil do usuário.
     *
     * @param id identificador do usuário
     * @param dto dados de atualização do perfil
     * @return UserResponseDTO com dados atualizados
     */
    @PutMapping("/{id}/profile")
    @Operation(summary = "Atualizar perfil do usuário", 
               description = "Atualiza nome, data de nascimento, sexo biológico e altura")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Perfil atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UserResponseDTO> updateUserProfile(
            @PathVariable UUID id,
            @RequestBody UpdateUserProfileDTO dto) {
        UserResponseDTO user = userService.updateUserProfile(id, dto);
        return ResponseEntity.ok(user);
    }

    /**
     * Atualiza preferências do usuário.
     * Regra: notificações só podem estar ativas se houver horário de treino definido.
     *
     * @param id identificador do usuário
     * @param dto dados de preferências
     * @return ResponseEntity sem corpo
     */
    @PutMapping("/{id}/preferences")
    @Operation(summary = "Atualizar preferências do usuário", 
               description = "Atualiza notificações e horário de treino. Notificações só ativas com horário definido.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Preferências atualizadas com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<Void> updateUserPreferences(
            @PathVariable UUID id,
            @RequestBody UpdateUserPreferencesDTO dto) {
        userService.updateUserPreferences(id, dto);
        return ResponseEntity.ok().build();
    }

    /**
     * Adiciona um novo objetivo ao usuário.
     *
     * @param id identificador do usuário
     * @param dto dados do objetivo
     * @return UserGoalResponseDTO com objetivo criado
     */
    @PostMapping("/{id}/goals")
    @Operation(summary = "Adicionar objetivo ao usuário", 
               description = "Cria um novo objetivo (HIPERTROFIA, EMAGRECIMENTO, PERFORMANCE, SAUDE)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Objetivo criado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UserGoalResponseDTO> addGoal(
            @PathVariable UUID id,
            @RequestBody CreateUserGoalDTO dto) {
        UserGoalResponseDTO goal = userService.addGoal(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(goal);
    }

    /**
     * Ativa um objetivo específico.
     * Garante que apenas um objetivo esteja ativo por usuário.
     *
     * @param goalId identificador do objetivo
     * @return UserGoalResponseDTO com objetivo ativado
     */
    @PutMapping("/goals/{goalId}/activate")
    @Operation(summary = "Ativar objetivo", 
               description = "Ativa um objetivo e desativa todos os outros do usuário. Apenas 1 objetivo pode estar ativo.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Objetivo ativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Objetivo não encontrado"),
        @ApiResponse(responseCode = "400", description = "Já existe outro objetivo ativo")
    })
    public ResponseEntity<UserGoalResponseDTO> activateGoal(@PathVariable UUID goalId) {
        UserGoalResponseDTO goal = userService.activateGoal(goalId);
        return ResponseEntity.ok(goal);
    }

    /**
     * Lista todos os objetivos do usuário.
     *
     * @param id identificador do usuário
     * @return lista de UserGoalResponseDTO
     */
    @GetMapping("/{id}/goals")
    @Operation(summary = "Listar objetivos do usuário", 
               description = "Retorna todos os objetivos do usuário (ativos e inativos)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de objetivos retornada"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<List<UserGoalResponseDTO>> getUserGoals(@PathVariable UUID id) {
        List<UserGoalResponseDTO> goals = userService.getUserGoals(id);
        return ResponseEntity.ok(goals);
    }

    /**
     * Busca o objetivo ativo do usuário.
     *
     * @param id identificador do usuário
     * @return UserGoalResponseDTO ou null se não houver objetivo ativo
     */
    @GetMapping("/{id}/goals/active")
    @Operation(summary = "Buscar objetivo ativo", 
               description = "Retorna o objetivo atualmente ativo do usuário, se existir")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Objetivo ativo retornado (pode ser null)"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UserGoalResponseDTO> getActiveGoal(@PathVariable UUID id) {
        UserGoalResponseDTO goal = userService.getActiveGoal(id);
        return ResponseEntity.ok(goal);
    }

    /**
     * Adiciona um registro corporal ao histórico do usuário.
     *
     * @param id identificador do usuário
     * @param dto dados do registro corporal (peso e medidas)
     * @return BodyRecordResponseDTO com registro criado
     */
    @PostMapping("/{id}/body-records")
    @Operation(summary = "Adicionar registro corporal", 
               description = "Adiciona um novo registro de peso e medidas corporais ao histórico evolutivo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Registro criado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<BodyRecordResponseDTO> addBodyRecord(
            @PathVariable UUID id,
            @RequestBody CreateBodyRecordDTO dto) {
        BodyRecordResponseDTO record = userService.addBodyRecord(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }

    /**
     * Busca o último registro corporal do usuário.
     *
     * @param id identificador do usuário
     * @return BodyRecordResponseDTO ou null se não houver registros
     */
    @GetMapping("/{id}/body-records/latest")
    @Operation(summary = "Buscar último registro corporal", 
               description = "Retorna o registro mais recente de peso e medidas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Último registro retornado (pode ser null)"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<BodyRecordResponseDTO> getLatestBodyRecord(@PathVariable UUID id) {
        BodyRecordResponseDTO record = userService.getLatestBodyRecord(id);
        return ResponseEntity.ok(record);
    }

    /**
     * Busca o histórico completo de registros corporais do usuário.
     *
     * @param id identificador do usuário
     * @return lista de BodyRecordResponseDTO ordenada do mais recente ao mais antigo
     */
    @GetMapping("/{id}/body-records/history")
    @Operation(summary = "Buscar histórico de registros corporais", 
               description = "Retorna todos os registros corporais do usuário ordenados do mais recente para o mais antigo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Histórico retornado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<List<BodyRecordResponseDTO>> getBodyRecordHistory(@PathVariable UUID id) {
        List<BodyRecordResponseDTO> history = userService.getBodyRecordHistory(id);
        return ResponseEntity.ok(history);
    }
}
