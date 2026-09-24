package domain.exception;

public class InvalidAtmOperationException extends  RuntimeException{
    public InvalidAtmOperationException(String message) {
        super(message);
    }
}
