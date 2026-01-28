package vn.tt.practice.practice.exception;

import jakarta.persistence.OptimisticLockException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            ObjectOptimisticLockingFailureException.class,
            OptimisticLockingFailureException.class,
            OptimisticLockException.class
    })
    public ResponseEntity<?> handleOptimisticLock(Exception ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", Instant.now().toString());
        body.put("status", 409);
        body.put("error", "Conflict");
        body.put("message", "Car was updated by another user. Please reload and try again.");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

//    @ExceptionHandler(ConflictException.class)
//    public ResponseEntity<?> handleConflict(ConflictException ex) {
//        Map<String, Object> body = new LinkedHashMap<>();
//        body.put("timestamp", Instant.now().toString());
//        body.put("status", 409);
//        body.put("error", "Conflict");
//        body.put("message", ex.getMessage());
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
//    }
}
