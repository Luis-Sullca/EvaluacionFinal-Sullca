package sise.sullca.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import sise.sullca.entity.Inquilino;
import sise.sullca.service.InquilinoService;

@Controller
@RequestMapping("/inquilino")
public class InquilinoController 
{

	@Autowired
	private InquilinoService inquilinoService;
	
	public InquilinoController() {
		// TODO Auto-generated constructor stub
	}
	
	@GetMapping("/listar")
	private String listar_GET(Map<String, Object> map)
	{
		return "Inquilino/ListarInquilino";
	}
	
	@GetMapping("/registrar")
	public String registrar_GET(Model model)
	{
		return "Inquilino/RegistrarInquilino";
	}
	
	@PostMapping("/registrar")
	public String registrar_POST()
	{
		return "redirect:/inquilino/listar";
	}
	
	@GetMapping("/editar/{inquilino_id}")
	public String editar_GET(Model model, @PathVariable Integer inquilino_id) 
	{
		return "Inquilino/EditarInquilino";
	}
	
	@PostMapping("/editar/{inquilino_id}")
	public String editar_POST()
	{
		return "redirect:/inquilino/listar";
	}
	
	@GetMapping("/borrar/{inquilino_id}")
	public String borrar_GET(Model model, @PathVariable Integer inquilino_id)
	{
		return "Inquilino/BorrarInquilino";
	}
	
	@PostMapping("/borrar/{inquilino_id}")
	public String borrar_POST(Inquilino inquilino)
	{
		return "redirect:/inquilino/listar";
	}
	
	@GetMapping
	public String detalle_GET(Model model, @PathVariable Integer inquilino_id)
	{
		return "Inquilino/DetalleInquilino";
	}
	
}
