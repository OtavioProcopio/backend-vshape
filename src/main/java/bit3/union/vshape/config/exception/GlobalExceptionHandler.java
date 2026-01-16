package bit3.union.vshape.config.exception;

import bit3.union.vshape.diet.exception.AlimentoNotFoundException;
import bit3.union.vshape.diet.exception.DietaNotFoundException;
import bit3.union.vshape.diet.exception.RefeicaoNotFoundException;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.shared.exception.SubscriptionNotFoundException;
import bit3.union.vshape.shared.response.ErrorResponseDTO;
import bit3.union.vshape.workout.exception.ExercicioNotFoundException;
import bit3.union.vshape.workout.exception.TreinoNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleUserNotFoundException(UserNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(SubscriptionNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleSubscriptionNotFoundException(SubscriptionNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(ExercicioNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleExercicioNotFoundException(ExercicioNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(TreinoNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleTreinoNotFoundException(TreinoNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(DietaNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleDietaNotFoundException(DietaNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(AlimentoNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleAlimentoNotFoundException(AlimentoNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(RefeicaoNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleRefeicaoNotFoundException(RefeicaoNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDTO> handleAccessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.FORBIDDEN, "Acesso negado", request);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadCredentialsException(BadCredentialsException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.FORBIDDEN, "Credenciais inválidas", request);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Ocorreu um erro interno no servidor", request);
    }

    private ResponseEntity<ErrorResponseDTO> buildResponse(HttpStatus status, String message, HttpServletRequest request) {
        ErrorResponseDTO error = new ErrorResponseDTO(
            status.value(),
            message,
            LocalDateTime.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(status).body(error);
    }
}
