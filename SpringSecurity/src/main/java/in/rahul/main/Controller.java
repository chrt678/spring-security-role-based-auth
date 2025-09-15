package in.rahul.main;

import org.springframework.web.bind.annotation.GetMapping;
@org.springframework.stereotype.Controller



public class Controller 
{
	
@GetMapping("/home")
public String home()
{
	return "home"; // html page.
}



@GetMapping("/home/admin")
public String handleAdmin()
{
return "admin_home"; // html page.
}



@GetMapping("/home/user")
public String handleUser()
{
return "user_home"; // html page.
}


@GetMapping("/login")
public String login()
{
return "custom_login"; // html page.
}

}
