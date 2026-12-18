package fr.epita.proxibanque_david_mvoula.excepttions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
