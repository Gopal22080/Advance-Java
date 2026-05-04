package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {   

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
		
	}
	//User ke password ko encrypt (hash) karke store 
	//karega aur compare bhi encrypted form me hi karega
	//password =1234 = /$2a$10$XyZabc123..... eeh hash value hoti he 
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
    	//Ye 2 users create karta hai memory me (temporary database)
    	// Aur Spring Security ko bolta hai: Login k time pe in users ko check karna
    	
    								// eeh sirf password check karta he only test k liye
        UserDetails user1 = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin123")
                .roles("ADMIN")
                .build();

        UserDetails user2 = User.withDefaultPasswordEncoder()
                .username("user")
                .password("user123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user1, user2);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

            		
            					//inko access karne k liye logib ki jarurat nahii
                .requestMatchers("/login", "/doLogin", "/fail","/logout","/reg","/adduser").permitAll() 
                //  Ye URLs sabke liye open hai (login page, login submit, fail page)
                //  Agar ye nahi diya → redirect loop aata hai

                .requestMatchers("/WEB-INF/jsps/**").permitAll() 
                // Mostly useless (WEB-INF direct access nahi hota browser se)

                .requestMatchers("/admin").hasRole("ADMIN") 
                //  Sirf ADMIN role wale hi /admin access kar sakte hai

                .requestMatchers("/user").hasRole("USER") 
                //  Sirf USER role wale hi /user access kar sakte hai

                .anyRequest().authenticated() 
                //  Baaki sab URLs ke liye login required hai
            )

            .formLogin(form -> form

                .loginPage("/login") 
                //  Custom login page (GET request)
                //  Browser me: localhost:8080/login

                .loginProcessingUrl("/doLogin") 
                //  Form submit hone ke baad ye URL hit hota hai
                //  Spring Security khud handle karta hai (controller nahi likhna)

                .defaultSuccessUrl("/home", true) 
                //  Login success → hamesha /home pe redirect

                .failureUrl("/fail") 
                //  Login fail → /fail pe redirect

                .permitAll() 
                //  Login related sab URLs public hai
            )
//login kiya toh logout bhii karna HI Padega
            .logout(logout -> logout

                .logoutUrl("/logout") 
                //  Is URL ko hit karte hi user logout ho jayega

                .logoutSuccessUrl("/login?logout=true") 
                //  Logout ke baad login page pe redirect with message
            );

        return http.build(); //  Final security configuration build ho raha hai
    }
}