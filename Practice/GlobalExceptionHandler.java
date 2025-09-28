package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;

// 1. Custom Exception
class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

// 2. Error Response POJO
class ErrorResponse {
    private LocalDateTime timestamp;
    private String message;
    private String details;
    private String errorCode;

    // Constructor
    public ErrorResponse(LocalDateTime timestamp, String message, String details, String errorCode) {
        this.timestamp = timestamp;
        this.message = message;
        this.details = details;
        this.errorCode = errorCode;
    }

    // Getters and setters
    // ... (omitted for brevity)
}

// 3. Global Exception Handler
@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle specific exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest request) {
        
        ErrorResponse errorResponse = new ErrorResponse(
            LocalDateTime.now(),
            ex.getMessage(),
            request.getDescription(false),
            "RESOURCE_NOT_FOUND"
        );
        
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    // Handle general exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(
            Exception ex, WebRequest request) {
        
        ErrorResponse errorResponse = new ErrorResponse(
            LocalDateTime.now(),
            ex.getMessage(),
            request.getDescription(false),
            "INTERNAL_SERVER_ERROR"
        );
        
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

// 4. Example Controller using the exception
@RestController
@RequestMapping("/api/users")
class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        throw new ResourceNotFoundException("User not found with id: " + id);
    }
}

/*
Key Interview Points:

1. @ControllerAdvice vs @RestControllerAdvice:
   - @ControllerAdvice: For traditional Spring MVC
   - @RestControllerAdvice: Combines @ControllerAdvice and @ResponseBody

2. Exception Handling Hierarchy:
   - Most specific exceptions should be handled first
   - Generic Exception handler should be last

3. Best Practices:
   - Create custom exceptions for business logic
   - Use meaningful error codes
   - Include timestamp for debugging
   - Don't expose sensitive information in error messages
   - Use appropriate HTTP status codes

4. Common Interview Questions:
   Q: How do you handle multiple exceptions with same logic?
   A: Use @ExceptionHandler({Exception1.class, Exception2.class})

   Q: How to make @ControllerAdvice specific to certain packages?
   A: Use @ControllerAdvice(basePackages = "com.example.controllers")

   Q: Difference between @ExceptionHandler and @ControllerAdvice?
   A: @ExceptionHandler is method-level, @ControllerAdvice is class-level for global handling

5. Testing Example:
   @Test
   public void whenResourceNotFound_thenReturn404() {
       ResponseEntity<ErrorResponse> response = 
           controller.handleResourceNotFoundException(
               new ResourceNotFoundException("Not found"),
               request
           );
       assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
   }
*/
