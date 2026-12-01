package nicolas.project.resources.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;
import nicolas.project.services.exceptions.DatabaseException;
import nicolas.project.services.exceptions.ResourceNotFoundException;

@ControllerAdvice // <- Intercepta as exceções para que o objeto execute um possivel tratamento.
public class ResourceExceptionHandler {
	
		@ExceptionHandler(ResourceNotFoundException.class) // <= Intercepta e trata exceções do tipo colocado entre parenteses.
		public ResponseEntity<StandardError> resourceNotFound(ResourceNotFoundException er, HttpServletRequest request) {
			String error = "Resource not found.";
			HttpStatus status = HttpStatus.NOT_FOUND;
			StandardError e = new StandardError(Instant.now(), status.value(), error, er.getMessage(), request.getRequestURI());
			return ResponseEntity.status(status).body(e);
		}
		
		@ExceptionHandler(DatabaseException.class) // <= Intercepta e trata exceções do tipo colocado entre parenteses.
		public ResponseEntity<StandardError> database(DatabaseException er, HttpServletRequest request) {
			String error = "Database error.";
			HttpStatus status = HttpStatus.BAD_REQUEST;
			StandardError e = new StandardError(Instant.now(), status.value(), error, er.getMessage(), request.getRequestURI());
			return ResponseEntity.status(status).body(e);
		}
}
