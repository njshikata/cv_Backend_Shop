package backend.example.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * MethodRestConfig
 * Cho phép dùng @PreAuthorize
 */
@Configuration
@EnableMethodSecurity
public class MethodRestConfig {
}

