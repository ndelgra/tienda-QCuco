package qcuco.tienda.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class InvalidStockException extends ResponseStatusException {
    public InvalidStockException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
