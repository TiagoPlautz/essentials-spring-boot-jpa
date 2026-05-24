package br.com.tiago.spring_boot_essentials_data_jpa.exception;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ErrorResponse {

    private String message;
    private Integer status;
}

