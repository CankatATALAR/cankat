package ecommerce.cankat.exception;

public class InvalidProductStateException extends RuntimeException{
    public InvalidProductStateException(String message){
        super(message);
    }
}
