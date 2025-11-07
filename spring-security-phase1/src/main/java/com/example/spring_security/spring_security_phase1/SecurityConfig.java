package com.example.spring_security.spring_security_phase1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

import static org.springframework.security.config.Customizer.withDefaults;

//istly by adding the dependecny auto behave usrrname=user and password onterminal auto apply to all controllers endpoints
// then this file no extra config or enbale somethig  auto by this file  upper bean filter username=user and pass on terminal
//
// by adding this class spring itself get to know that by annoation now this i need to take care of securty
//



//using h2 database

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    DataSource dataSource;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF (useful for APIs)
                .csrf(csrf -> csrf.disable())

                // Authorize all incoming requests
                .authorizeHttpRequests(auth -> auth
                                .  requestMatchers("/h2-console/**").permitAll()
                                .anyRequest().
//                        permitAll()  // allow all endpoints without authentication
        authenticated()
                )
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Disable default login form (optional)
//                .formLogin(withDefaults());
                .httpBasic(withDefaults());

//        for h2-db that is not visible on browserr to make that visibl using labmda

        http.headers(headers->
                headers.frameOptions(frameOptions->frameOptions.sameOrigin()));
        return http.build();
    }
    //as soon as you will define this bean now password on terminal will not be genrated now the password will bethese from
// two these any username and password use anf for ceratin api restricted use that username and passowrd for that
    @Bean
    public UserDetailsService userDetailsService(){

        UserDetails user1= User.withUsername("user1")
                .password("{noop}password1")
                .roles("USER").build();


        UserDetails admin= User.withUsername("user2")
                .password("{noop}password2")
                .roles("ADMIN").build();

//return new InMemoryUserDetailsManager(user,admin);




//        using h2-db -ist add tow depen h2 anmd statrter jpa
        //and in the resources put schema.sql these tables needed for auth
//<dependency>
//			<groupId>org.springframework.boot</groupId>
//			<artifactId>spring-boot-starter-data-jpa</artifactId>
//		</dependency>
//http://localhost:8080/h2-console

//        spring.application.name=spring-security-phase1
//        spring.h2.console.enabled=true
//        spring.datasource.url=jdbc:h2:mem:testdb
//        spring.datasource.driver-class-name=org.h2.Driver
//        spring.datasource.username=sa
//        spring.datasource.password=
//                spring.sql.init.mode=always
//        spring.sql.init.schema-locations=classpath:schema.sql
//        spring.sql.init.data-locations=classpath:data.sql

        JdbcUserDetailsManager userDetailsManager=new JdbcUserDetailsManager(dataSource);
        userDetailsManager.createUser(user1);
        userDetailsManager.createUser(admin);
        return userDetailsManager;
    }


}
