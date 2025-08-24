package Superior.phoneshop.serviceImpl;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import Superior.phoneshop.config.security.AuthUser;
import Superior.phoneshop.config.security.RoleEnum;
import Superior.phoneshop.config.security.UserService;
import Superior.phoneshop.entity.Role;
import Superior.phoneshop.entity.User;
import Superior.phoneshop.exception.API_Exception;
import Superior.phoneshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Primary
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;

    @Override
    public Optional<AuthUser> findUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new API_Exception(HttpStatus.NOT_FOUND, "User not found."));

        Set<SimpleGrantedAuthority> authorities = user.getRole().stream()
            .map(Role::getRole) // assumes this returns the role name string
            .map(this::safeMapToRoleEnum)
            .flatMap(Optional::stream)
            .flatMap(roleEnum -> roleEnum.getAuthorities().stream())
            .map(auth -> new SimpleGrantedAuthority(auth.getAuthority()))
            .collect(Collectors.toSet());

        AuthUser authUser = AuthUser.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .authorities(authorities)
            .accountNonExpired(user.isAccountNonExpired())
            .accountNonLocked(user.isAccountNonLocked())
            .credentialsNonExpired(user.isCredentialsNonEpired())
            .enabled(user.isEnabled())
            .build();

        return Optional.of(authUser);
    }

    private Optional<RoleEnum> safeMapToRoleEnum(String roleName) {
        if (roleName == null || roleName.isBlank()) {
            log.warn("Skipping role with null or blank name");
            return Optional.empty();
        }
        try {
            return Optional.of(RoleEnum.valueOf(roleName.toUpperCase()));
        } catch (IllegalArgumentException e) {
            log.warn("Skipping unknown role: {}", roleName);
            return Optional.empty();
        }
    }
}
