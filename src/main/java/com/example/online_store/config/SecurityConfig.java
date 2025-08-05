//package com.example.online_store.config;
//
//
//import com.example.online_store.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.aspectj.lang.annotation.RequiredTypes;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//@Configuration
//@EnableWebSecurity
//@RequiredArgsConstructor
//public class SecurityConfig {
//
//    //=== Внедряемые зависимости ===//
//    private final UserRepository userRepository; // ← Репозиторий для работы с пользователями
//    private final JwtAuthenticationFilter jwtAuthFilter; // ← Кастомный фильтр для JWT
//
//    public SecurityConfig(UserRepository userRepository, JwtAuthenticationFilter jwtAuthFilter) {
//        this.userRepository = userRepository;
//        this.jwtAuthFilter = jwtAuthFilter;
//    }
//
//    //=== Конфигурация цепочки фильтров ===//
//    @Bean // ← Регистрируем бин в Spring-контексте
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                //-- Отключаем CSRF защиту --//
//                .csrf().disable() // ← CSRF не нужен для API с JWT (токен в header)
//
//                //-- Настройка правил доступа --//
//                .authorizeRequests()
//                // Разрешаем всем доступ к эндпоинтам аутентификации
//                .antMatchers("/api/auth/*").permitAll()
//
//                // Все остальные запросы требуют аутентификации
//                .anyRequest().authenticated()
//                .and()
//
//                //-- Настройка сессий --//
//                .sessionManagement()
//                // Без сессий (JWT - stateless подход)
//                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//                .and()
//
//                //-- Добавляем кастомные фильтры --//
//                // Наш JWT-фильтр будет работать ДО стандартной аутентификации
//                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
//
//        return http.build(); // Собираем конфигурацию
//    }
//
//    //=== Бин сервиса пользователей ===//
//    @Bean
//    public UserDetailsService userDetailsService() {
//        // Лямбда-реализация UserDetailsService
//        return username -> userRepository.findByUsername(username)
//                // Если пользователь не найден - кидаем исключение
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//    }
//
//    //=== Бин кодировщика паролей ===//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        // Используем BCrypt с дефолтными настройками
//        return new BCryptPasswordEncoder();
//    }
//
//    //=== Бин менеджера аутентификации ===//
//    @Bean
//    public AuthenticationManager authenticationManager(
//            AuthenticationConfiguration config) throws Exception {
//        // Стандартная реализация менеджера
//        return config.getAuthenticationManager();
//    }
//}
//








