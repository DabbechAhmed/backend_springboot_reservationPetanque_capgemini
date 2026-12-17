package dev.capgemini.backend.springboot.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message){ super(message);}
}
