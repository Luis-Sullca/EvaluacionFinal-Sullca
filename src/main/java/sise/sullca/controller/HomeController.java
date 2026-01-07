package sise.sullca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController 
{

	public HomeController() {
		// TODO Auto-generated constructor stub
	}
	
	@GetMapping("/home")
	public String welcome_GET() {
		return "Index";
	}

}
