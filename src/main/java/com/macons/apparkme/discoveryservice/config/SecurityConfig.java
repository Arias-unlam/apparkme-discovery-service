package com.macons.apparkme.discoveryservice.config;

//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;

import javax.ws.rs.HttpMethod;

//@Configuration
public class SecurityConfig /*extends WebSecurityConfigurerAdapter*/ {

//    @Value("${app.eureka.username}")
//    private String username;
//
//    @Value("${app.eureka.password}")
//    private String password;
//
//    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//        auth.inMemoryAuthentication()
//                .passwordEncoder(NoOpPasswordEncoder.getInstance())
//                .withUser("admin").password("admin")
//                .authorities("ADMIN");
//    }
//
//    protected void configure(HttpSecurity http) throws Exception {
//        http.sessionManagement()
//                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED).and()
//                .httpBasic().and()
//                .authorizeRequests()
//                .antMatchers(HttpMethod.GET, "/*").hasRole("ADMIN")
//                .antMatchers("/**", "/eureka/css/**","/eureka/images/**","/eureka/fonts/**", "/eureka/js/**").permitAll()
//                .and().csrf().disable();
////        http.csrf().disable()
////                .authorizeRequests().anyRequest()
////                .authenticated()
////                .and()
////                .httpBasic(ht -> ht.disable());
//    }

}
