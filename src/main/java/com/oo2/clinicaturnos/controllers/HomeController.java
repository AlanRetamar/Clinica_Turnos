package com.oo2.clinicaturnos.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
//ruta http://localhost:8080/
@RequestMapping("/")
public class HomeController {
	
	@GetMapping("")
	public String helloWorld() {
		//carpeta/archivo html acceso al recurso
		return "home/index";
	}
}
