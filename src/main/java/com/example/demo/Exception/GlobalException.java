package com.example.demo.Exception;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalException {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex , HttpServletRequest req){
        HttpStatus status= HttpStatus.NOT_FOUND;
        ApiError err= new ApiError(LocalDateTime.now(),status.value(),status.getReasonPhrase(),ex.getMessage(),req.getRequestURI());
        return  new ResponseEntity<>(err,status);
    }


    @ExceptionHandler(OperationFailedException.class)
    public ResponseEntity<ApiError> handleOperationFailed(OperationFailedException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String msg = String.format("Operation '%s' failed: %s", ex.getOperation(), ex.getMessage());
        ApiError err = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), msg, req.getRequestURI());
        return new ResponseEntity<>(err, status);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        ApiError err = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, req.getRequestURI());
        return new ResponseEntity<>(err, status);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiError err = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), ex.getMessage(), req.getRequestURI());
        return new ResponseEntity<>(err, status);

    }





}
