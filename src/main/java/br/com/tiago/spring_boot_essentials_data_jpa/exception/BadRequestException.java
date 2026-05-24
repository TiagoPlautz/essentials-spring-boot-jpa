package br.com.tiago.spring_boot_essentials_data_jpa.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
