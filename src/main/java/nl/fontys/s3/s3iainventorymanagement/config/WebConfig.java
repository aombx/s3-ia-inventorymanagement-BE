package nl.fontys.s3.s3iainventorymanagement.config;

import nl.fontys.s3.s3iainventorymanagement.config.security.auth.AuthenticationRequestFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableWebSecurity
@EnableMethodSecurity(jsr250Enabled = true)
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${corsheader}")
    private String corsHeader;

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        String[] corsHeaders = new String[1];
        corsHeaders[0] = corsHeader;

        registry.addMapping("/**") // Allow CORS for all endpoints
                .allowedOrigins(corsHeaders) // Set allowed origins
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // Set allowed HTTP methods
                .allowedHeaders("*") // Allow all headers
                .allowCredentials(true) // Allow credentials (cookies, authentication)
                .maxAge(3600); // Set how long the response from a pre-flight request can be cached

        // Explicitly allow WebSocket endpoint
        registry.addMapping("/ws/**")
                .allowedOrigins(corsHeaders)
                .allowCredentials(true)
                .allowedHeaders("*")
                .allowedMethods("GET", "POST", "OPTIONS")
                .maxAge(3600);
    }

    private static final String[] SWAGGER_UI_RESOURCES = {
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/swagger-ui.html",
            "/swagger-ui/**"
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity,
                                           AuthenticationEntryPoint authenticationEntryPoint,
                                           AuthenticationRequestFilter authenticationRequestFilter) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable) // Disable CSRF for stateless APIs
                .formLogin(AbstractHttpConfigurer::disable) // Disable form login for APIs
                .sessionManagement(configurer ->
                        configurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Stateless session
                .authorizeHttpRequests(registry -> registry
                        // Allow preflight OPTIONS requests for all endpoints
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/ws/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/users/**", "/auth/login","/products","/inventory").permitAll()
//                        .requestMatchers(HttpMethod.GET, "/products/**","/inventory/**").permitAll() // Allow GET requests to /products
//                        .requestMatchers(HttpMethod.PUT, "/products/**","/inventory/**").permitAll() // Allow PUT requests to /products
//                        .requestMatchers(HttpMethod.DELETE, "/products/**","/inventory/**").permitAll() // Allow DELETE requests to /products

                        // Allow Swagger resources without authentication
                        .requestMatchers(SWAGGER_UI_RESOURCES).permitAll()
                        // Enforce authentication for all other requests
                        .anyRequest().authenticated()
                )
                .exceptionHandling(configurer -> configurer.authenticationEntryPoint(authenticationEntryPoint))
                .addFilterBefore(authenticationRequestFilter, UsernamePasswordAuthenticationFilter.class); // Add custom authentication filter

        return httpSecurity.build();
    }
}
