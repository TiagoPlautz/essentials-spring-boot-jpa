package br.com.tiago.spring_boot_essentials_data_jpa.controller;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.LoginRequestDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.RegisterRequestDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.TokenResponseDto;
import br.com.tiago.spring_boot_essentials_data_jpa.services.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public void register(@RequestBody @Valid RegisterRequestDto registerRequestDto) throws Exception{
        authenticationService.register(registerRequestDto);
    }

    @PostMapping("/login")
    public TokenResponseDto login(@RequestBody @Valid LoginRequestDto loginRequestDto) throws Exception{
        return authenticationService.login(loginRequestDto);
    }
}
