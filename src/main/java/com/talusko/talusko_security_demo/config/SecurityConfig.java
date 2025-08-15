package com.talusko.talusko_security_demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Autowired
    JwtFilter jwtFilter;


    // ============= THIS IS SECURITYFILTERCHAIN =============
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf-> csrf.disable());
        http.authorizeHttpRequests(request -> request
                .requestMatchers("/login","/register").permitAll()
                .anyRequest().authenticated());
        // http.formLogin(Customizer.withDefaults());
        http.httpBasic(withDefaults());
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ============  LET'S WORK WITH DATABASE ================

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    //========= Get AuthenticationManager from AuthenticationConfiguration ===========
    @Bean 
    public AuthenticationManager authenticationManger(AuthenticationConfiguration config)throws Exception{
        return config.getAuthenticationManager();
        
    }






    // ======  THIS IS DEFAULT AUTHENTICATION PROVIDER, =======
    // @Bean
    // public UserDetailsService userDetailsService(){
    //     UserDetails user1 = User
    //         .withUsername("aditya")
    //         .password("{noop}pass")
    //         .roles("USER")
    //         .build();

    //     UserDetails user2 = User
    //         .withUsername("samu")
    //         .password("{noop}pass")
    //         .roles("USER")
    //         .build();
            
    //     return new InMemoryUserDetailsManager(user1,user2);
    // }
}
