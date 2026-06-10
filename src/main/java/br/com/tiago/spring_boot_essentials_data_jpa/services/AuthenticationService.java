package br.com.tiago.spring_boot_essentials_data_jpa.services;

import br.com.tiago.spring_boot_essentials_data_jpa.config.TokenProvider;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.AlunoDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.LoginRequestDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.RegisterRequestDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.TokenResponseDto;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AlunosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.RolesEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.BadRequestException;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAlunosRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IRolesRepository;
import enums.RoleTypeEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final IAlunosRepository alunosRepository;
    private final IRolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;

    @Value("${JWT_EXPIRATION:9000000}")
    private long expirationTime;

    public void register(RegisterRequestDto dto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(dto.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Já existe um aluno cadastrado com o email: " + dto.getEmail());
        }

        RolesEntity role = rolesRepository.findByNome(RoleTypeEnum.ROLE_ALUNO.name())
                        .orElseGet(() -> rolesRepository.save(RolesEntity.builder()
                                .nome(RoleTypeEnum.ROLE_ALUNO.name())
                                .build()));

        alunosRepository.save(AlunosEntity.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .roles(Set.of(role))
                .senha(passwordEncoder.encode(dto.getSenha()))
                .build());

    }

    public TokenResponseDto login(LoginRequestDto dto) throws Exception {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha()));
            String token = tokenProvider.gerarToken(authentication);

            return new TokenResponseDto(token, expirationTime);
        } catch (BadCredentialsException e) {
            throw new BadRequestException("Credenciais inválidas");
        } catch (Exception e) {
            throw e;
        }
    }

}
