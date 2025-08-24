package Superior.phoneshop.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String firstName;
	private String lastName;
	private String username;
	private String password;
	
	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Role> role;
	private boolean accountNonExpired;
	private boolean accountNonLocked;
	private boolean credentialsNonEpired;
	private boolean enabled;
}
