package com.api_gateway.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

// In this security class we are doing reactive/async programing
@Component
@EnableWebFluxSecurity
public class SecurityConfig {

    @Autowired
    private ConfigRoleExtractorBean roleExtractorBean;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity httpSecurity) {
        httpSecurity.cors(ServerHttpSecurity.CorsSpec::disable)
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex ->
                        ex.pathMatchers(HttpMethod.GET)
                                .permitAll()
                                .pathMatchers(HttpMethod.POST,"/foods/**").hasRole("ADMIN")
                                .pathMatchers(HttpMethod.POST, "/restaurants/**").hasRole("ADMIN")
                                .anyExchange().authenticated()
                )
                .oauth2ResourceServer(config
                        -> config.jwt(jwt -> jwt.jwtAuthenticationConverter(roleExtractor())));
        return httpSecurity.build();
    }

    // we have to pass in the authentication converter
    // that why we have created the roleExtractor
    public Converter<Jwt, Mono<AbstractAuthenticationToken>> roleExtractor() {
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(roleExtractorBean);
        return new ReactiveJwtAuthenticationConverterAdapter(jwtAuthenticationConverter);
    }
}
