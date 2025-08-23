package Superior.phoneshop.serviceImpl;

import java.util.Optional;
import java.util.Set;

import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import Superior.phoneshop.config.security.AuthUser;
import Superior.phoneshop.config.security.RoleEnum;
import Superior.phoneshop.config.security.UserService;
import Superior.phoneshop.entity.User;
import Superior.phoneshop.exception.API_Exception;
import Superior.phoneshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Primary
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
	
	@Override
	public Optional<AuthUser> findUserByUsername(String username) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new API_Exception(HttpStatus.NOT_FOUND, "User not found."));
		
		AuthUser authUser = AuthUser.builder()
				.username(user.getUsername())
				.password(user.getPassword())
				.authorities(getAuthorities(user.getRole()))
				.accountNonExpired(user.isAccountNonExpired())
				.accountNonLocked(user.isAccountNonLocked())
				.credentialsNonExpired(user.isCredentialsNonEpired())
				.enabled(user.isEnabled())
				.build();
		return Optional.ofNullable(authUser);
	}

	private Set<? extends GrantedAuthority> getAuthorities(RoleEnum role) {
		// TODO Auto-generated method stub
		return null;
	}

}
