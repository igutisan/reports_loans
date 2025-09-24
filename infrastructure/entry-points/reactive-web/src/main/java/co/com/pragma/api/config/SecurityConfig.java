package co.com.pragma.api.config;

import co.com.pragma.api.jwt.JwtAuthenticationManager;
import co.com.pragma.api.jwt.SecurityContextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import reactor.core.publisher.Mono;


@RequiredArgsConstructor
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
@Configuration
public class SecurityConfig {

    private final JwtAuthenticationManager jwtAuthenticationManager;
    private final SecurityContextRepository securityContextRepository;

    @Bean

    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges ->
                        exchanges.pathMatchers("/actuator/**").permitAll()
                                .pathMatchers("/swagger-ui/**",
                                        "/v3/api-docs/**",
                                        "/webjars/swagger-ui/**").permitAll()
                                .anyExchange().authenticated()
                )
                .exceptionHandling(exceptionHandling -> exceptionHandling

                        .authenticationEntryPoint((exchange, ex) -> Mono.error(ex))


                        .accessDeniedHandler((exchange, ex) -> Mono.error(ex))
                )
                .authenticationManager(jwtAuthenticationManager)
                .securityContextRepository(securityContextRepository)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .build();
    }
}



