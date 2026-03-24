package py.edu.ucsa.java_web_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/backend/data")
public class HolaMundoController {
	
	@GetMapping("/saludo")
	public String saludar() {
		return "Hola desde Spring Boot";
	}
	
	@GetMapping("/saludo-personalizado")
	public String saludarPersonalizado(@RequestParam String nombre) {
	return "Hola " + nombre + ", bienvenido al curso";
	}

}
