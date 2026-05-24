package spring_boot.session08ex04.advice;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import spring_boot.session08ex04.exeption.AccessDeniedException;
import spring_boot.session08ex04.exeption.ResourceNotFoundException;
import spring_boot.session08ex04.model.dto.ErrorResponseDto;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //Xử lý ResourceNotFoundExeption
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto>
    handleNotFound(ResourceNotFoundException ex) {
        ErrorResponseDto response = new ErrorResponseDto();
        response.setStatus(404);
        response.setError("Not Found");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    //Xử lý AccessDeniedException
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDto>
    handleAccessDenied(AccessDeniedException ex) {
        ErrorResponseDto response = new ErrorResponseDto();
        response.setStatus(403);
        response.setError("Forbidden");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    //Xử lý Validation
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto>
    handleValidation(ConstraintViolationException ex) {
        ErrorResponseDto response = new ErrorResponseDto();
        response.setStatus(400);
        response.setError("Bad Request");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
