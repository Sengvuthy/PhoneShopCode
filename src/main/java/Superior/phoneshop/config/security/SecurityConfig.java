package Superior.phoneshop.config.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private PasswordEncoder passwordEncoder;
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
            	.requestMatchers("/","index.html","css/**","js/**").permitAll()
            	.requestMatchers("/brands").hasRole("SALE")
                .anyRequest().authenticated() // Require authentication for all requests
                .and()
            .httpBasic(); // Enable Basic Authentication
        return http.build(); // Build the SecurityFilterChain
    }
    
    @Bean
    protected UserDetailsService userDetailsService() {
    	
    	InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
    	
    	UserDetails user1 = User.builder()
    			.username("dara")
    			.password(passwordEncoder.encode("dara123"))
    			.roles("SALE")
    			.build();
    	
    	UserDetails user2 = User.builder()
    			.username("thida")
    			.password(passwordEncoder.encode("thida123"))
    			.roles("ADMIN")
    			.build();
    	UserDetailsService userDetailsService = new InMemoryUserDetailsManager(user1, user2);
    	return userDetailsService;
    }
}
