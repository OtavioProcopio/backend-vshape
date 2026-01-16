package bit3.union.vshape.workout.controller;

import bit3.union.vshape.workout.dto.CreateExercicioDTO;
import bit3.union.vshape.workout.dto.ExercicioResponseDTO;
import bit3.union.vshape.workout.service.ExercicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controller REST para gerenciamento de exercícios.
 */
@RestController
@RequestMapping("/api/workout/exercicios")
@Tag(name = "Workout - Exercícios", description = "Gerenciamento de exercícios físicos")
public class ExercicioController {

    private final ExercicioService exercicioService;

    public ExercicioController(ExercicioService exercicioService) {
        this.exercicioService = exercicioService;
    }

    /**
     * Lista todos os exercícios disponíveis (padrão + personalizados).
     */
    @GetMapping
    @Operation(summary = "Listar todos os exercícios", description = "Retorna a lista completa de exercícios disponíveis")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<ExercicioResponseDTO>> listarTodos() {
        return ResponseEntity.ok(exercicioService.listarTodos());
    }

    /**
     * Lista apenas os exercícios padrão do sistema.
     */
    @GetMapping("/padroes")
    @Operation(summary = "Listar exercícios padrão", description = "Retorna apenas os exercícios padrão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<ExercicioResponseDTO>> listarPadroes() {
        return ResponseEntity.ok(exercicioService.listarPadroes());
    }

    /**
     * Busca um exercício por ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar exercício por ID", description = "Retorna os detalhes de um exercício específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Exercício encontrado"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Exercício não encontrado")
    })
    public ResponseEntity<ExercicioResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(exercicioService.buscarPorId(id));
    }

    /**
     * Busca exercícios por músculo alvo.
     */
    @GetMapping("/musculo/{musculoAlvo}")
    @Operation(summary = "Buscar exercícios por músculo", description = "Retorna exercícios que trabalham um músculo específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<ExercicioResponseDTO>> buscarPorMusculo(@PathVariable String musculoAlvo) {
        return ResponseEntity.ok(exercicioService.buscarPorMusculoAlvo(musculoAlvo));
    }

    /**
     * Busca exercícios por equipamento.
     */
    @GetMapping("/equipamento/{equipamento}")
    @Operation(summary = "Buscar exercícios por equipamento", description = "Retorna exercícios que usam um equipamento específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<List<ExercicioResponseDTO>> buscarPorEquipamento(@PathVariable String equipamento) {
        return ResponseEntity.ok(exercicioService.buscarPorEquipamento(equipamento));
    }

    /**
     * Cria um novo exercício personalizado.
     */
    @PostMapping
    @Operation(summary = "Criar exercício personalizado", description = "Cria um novo exercício customizado pelo usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Exercício criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<ExercicioResponseDTO> criar(@Valid @RequestBody CreateExercicioDTO dto) {
        ExercicioResponseDTO exercicio = exercicioService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(exercicio);
    }

    /**
     * Deleta um exercício personalizado.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar exercício", description = "Remove um exercício personalizado (exercícios padrão não podem ser deletados)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Exercício deletado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa de deletar exercício padrão"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Exercício não encontrado")
    })
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        exercicioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
