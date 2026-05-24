package br.com.tiago.spring_boot_essentials_data_jpa.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
