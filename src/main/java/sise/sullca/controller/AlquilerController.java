package sise.sullca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import sise.sullca.service.AlquilerService;

@Controller
@RequestMapping("/alquiler")
public class AlquilerController 
{
	@Autowired
	private AlquilerService alquilerService;

	public AlquilerController() {
		// TODO Auto-generated constructor stub
	}
	
	

}
