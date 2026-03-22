package spring.project.SpringBoot.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    //private final UserDetailsService userDetailsService;
    private RSAKey rsaKey;

    /*public SecurityConfig(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;}*/
    

    /*Helps to generate public and private key*/
    @Bean
    public JWKSource<SecurityContext> jwkSource(){
        rsaKey = Jwks.generateRsa();
        JWKSet jwkSet = new JWKSet(rsaKey);
        return (jwkSelector, securityContext) -> jwkSelector.select(jwkSet);
    }

    @Bean
    public static PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    /*Override*/
    @Bean
    public AuthenticationManager authManager(UserDetailsService userDetailsService) {
        //DaoAuthenticationProvider 
        var authProvider = new DaoAuthenticationProvider();
        authProvider.setPasswordEncoder(passwordEncoder());
        authProvider.setUserDetailsService(userDetailsService);
        return new ProviderManager(authProvider);
    }

    /*Decoding Step 6*/
    @Bean
    JwtDecoder jwtDecoder() throws JOSEException{
        return NimbusJwtDecoder.withPublicKey(rsaKey.toRSAPublicKey()).build();
    }
    
    /*Encoding Step 5*/
    @Bean
    JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwks) {
        return new NimbusJwtEncoder(jwks);
    }

    /*This section is allows the pages for access. Step 1*/

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
            .csrf(csrf -> csrf.ignoringRequestMatchers("/db-console/**"))
            .headers(headers -> headers.frameOptions().sameOrigin())
            .authorizeHttpRequests((authorize) -> authorize
            .requestMatchers("/api/v1/auth/token").permitAll()
            .requestMatchers("/api/v1/auth/users/add").permitAll()
            //.requestMatchers("/api/v1/album/albums/add").permitAll()
            .requestMatchers("/api/v1/auth/profile/update-password").authenticated()
            .requestMatchers("/api/v1/auth/profile/delete").authenticated()
            .requestMatchers("/api/v1/auth/users").hasAuthority("SCOPE_ADMIN")
            .requestMatchers("/api/v1/auth/users/{user_id}/update-authorities").hasAuthority("SCOPE_ADMIN")
            .requestMatchers("/api/v1/auth/profile").authenticated()
            .requestMatchers("/**").permitAll()
            .requestMatchers("/swagger-ui/**").permitAll()
            .requestMatchers("/v3/api-docs/**").permitAll()
            .requestMatchers("/db-console/**").permitAll())

            /*This section is enableing oauth2 resource server. Backend is worked as oauth2 resourece server. It will produced token whenever there is a requirement. Step 2*/
            .oauth2ResourceServer(OAuth2ResourceServerConfigurer::jwt) // Configuring OAuth2 JWT support

            /*Restful Api is staeless. We are marking this as stateless. step 3*/
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
            http.csrf().disable();
            http.headers().frameOptions().disable();
        return http.build();    
    }

    
}
