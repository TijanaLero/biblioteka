package rs.biblioteka.biblioteka.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.exception.SystemException;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiExceptionResponse> handleBusinessException(BusinessException ex){
        ApiExceptionResponse response = new ApiExceptionResponse(
                ex.getMessage(),
                LocalDateTime.now()
        );
        log.debug("Greska! ",ex);
        return ResponseEntity.status(ex.getCode()).body(response);
    }

    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ApiExceptionResponse> handleSystemException(SystemException ex){
        ApiExceptionResponse response = new ApiExceptionResponse(
                "Greska na serveru: " + ex.getMessage(),
                LocalDateTime.now()
        );
        log.error("SystemException! ", ex);
        return ResponseEntity.status(500).body(response);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiExceptionResponse> handleInvalidArgument(MethodArgumentNotValidException ex){
        List<String> errorMessages = ex.getBindingResult().getFieldErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        String userFriendlyMessage = String.join(", ", errorMessages);

        ApiExceptionResponse response = new ApiExceptionResponse(userFriendlyMessage, LocalDateTime.now());

        log.debug("Greska validacija! ",ex);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiExceptionResponse> handleException(Exception ex){
        ApiExceptionResponse response = new ApiExceptionResponse(
                "Neocekivana greska: " + ex.getMessage(),
                LocalDateTime.now()
        );
        log.error("Neocekivani exception! ", ex);
        return ResponseEntity.status(500).body(response);
    }
}
