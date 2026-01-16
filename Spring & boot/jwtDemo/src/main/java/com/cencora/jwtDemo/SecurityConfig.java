package com.cencora.jwtDemo;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.User;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration

@EnableWebSecurity

public class SecurityConfig {

    @Autowired

    private JwtFilter jwtFilter;

    //It is needed for authentication of user in AuthController

    @Bean

    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();

    }

    @Bean

    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http

                .csrf(csrf -> csrf.disable())		//disabled because it is for browser based sessions

                //authorization rule

                .authorizeHttpRequests(auth -> auth

                                .requestMatchers("/auth/login").permitAll()	//Anyone can access, everything else must be authenticated

                                .requestMatchers("/test").permitAll()

                        //.anyRequest().permitAll()

                        .anyRequest().authenticated()

                )

                .sessionManagement(session ->

                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)	//Do not remember the users between request, Do not store user in HTTP session, every request must authenticate itself

                )

                //jwtFilter runs before Spring checks authentication (username and password)

                //then Controller runs (if allowed)

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }

    @Bean

    public UserDetailsService userDetailsService() {

        UserDetails admin = User.withUsername("root")

                .password("{noop}root123")

                //.roles("ADMIN")

                .build();

        return new InMemoryUserDetailsManager(admin);

    }

}
