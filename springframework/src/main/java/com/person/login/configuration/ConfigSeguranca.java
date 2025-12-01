package com.person.login.configuration;

import com.person.login.security.SegurancaJWT;
import com.person.login.security.JwtFiltroAutenticacao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class ConfigSeguranca {
    @Bean
    public PasswordEncoder encoderDeSenha() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager gerenciadorAutenticacao(
            HttpSecurity http,
            PasswordEncoder encoder,
            UserDetailsService detalhesUsuario) throws Exception {

        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(detalhesUsuario).passwordEncoder(encoder);

        return authBuilder.build();
    }

    @Bean
    public SecurityFilterChain cadeiaDeFiltros(
            SegurancaJWT jwtSecurity,
            HttpSecurity http,
            UserDetailsService usuarios) throws Exception {

        JwtFiltroAutenticacao filtroJwt = new JwtFiltroAutenticacao(jwtSecurity, usuarios);

        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sessao -> sessao.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(autz -> autz
                        .requestMatchers("/modulo2/v1/auth/usuario/**", "/modulo2/v1/auth/login/**").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(filtroJwt, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
