package in.rahul.main.models;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService
{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	Optional<in.rahul.main.models.User> user=	userRepository.findByUsername(username);
		if(user.isPresent())
		{
			
		var userObj=user.get();
			
		return User.builder()
			.username(userObj.getUsername())
			.password(userObj.getPassword())
			.roles(userObj.getRole())
			.build();
		}
		else
		{
			throw new UsernameNotFoundException(username);
		}
		//return null;
		
	}

	

}
