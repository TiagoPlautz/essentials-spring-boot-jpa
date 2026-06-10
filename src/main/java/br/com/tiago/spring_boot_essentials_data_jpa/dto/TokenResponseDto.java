package br.com.tiago.spring_boot_essentials_data_jpa.dto;

import java.io.Serializable;

public record TokenResponseDto(String token, long expiresIn) {
}
