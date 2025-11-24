package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	private static final String ENCODED_PASSWORD = "{bcrypt}$2a$10$FdJPF9OMOR7aMZqR9gFafeGXkN9sQMA4zgsTwM4jOKy0DzMELSF7i";
	private static final String ENCODED_PASSWORD2 = "{bcrypt}$2a$10$2Un1sHcqEwyiw4asShfd9.jkOGhRQO0zQ3UPlX9c6LfYEwwJLCFSO";
	private static final String ENCODED_PASSWORD3 = "{bcrypt}$2a$10$uL02jt4sDdAUePNLT3XJM.Cdk6nV849Ls1OIAeDPHiMLl6OspxFEm";

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(
				(requests) -> requests.requestMatchers("/", "/home").permitAll().anyRequest().authenticated())
				.formLogin((form) -> form.loginPage("/login").permitAll()).logout((logout) -> logout.permitAll());

		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService() {

		UserDetails user = User.builder().username("user").password(ENCODED_PASSWORD).roles("USER").build();

		UserDetails user2 = User.builder().username("manolito").password(ENCODED_PASSWORD2).roles("USER").build();

		UserDetails user3 = User.builder().username("EustaquioHabichuela").password(ENCODED_PASSWORD3).roles("USER")
				.build();

		return new InMemoryUserDetailsManager(user, user2, user3);
	}

}