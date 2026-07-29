package travel_project.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults()) // 1. Kích hoạt cấu hình CORS từ WebConfig
                .csrf(csrf -> csrf.disable())   // 2. Tắt CSRF
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // 3. CHO PHÉP TẤT CẢ REQUEST PREFLIGHT (OPTIONS)
                        .requestMatchers("/api/v1/auth/**").permitAll()        // 4. Cho phép Đăng nhập / Đăng ký không cần token
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}