package py.edu.ucsa.backend.controller;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import py.edu.ucsa.backend.dto.BackendData;
import py.edu.ucsa.backend.dto.BackendDataRecord;

@RestController
@RequestMapping("/api/v1/backend/data")
public class HolaMundoController {
	
	@GetMapping("/full")
	public ResponseEntity<?> getBackendData(){
		
//		BackendData data = new BackendData();
//		data.setProjectName("java-web-backend-pedroa");
//		data.setProjectVersion("0.0.1-SNAPSHOT");
//		data.setProjectVersionDate(LocalDate.now());
		
		BackendDataRecord dataRecord = new BackendDataRecord("java-web-backend-pedroa", "0.0.1-SNAPSHOT", LocalDate.now());
		return ResponseEntity.ok(dataRecord);
		
	}
	
	@GetMapping("/saludo")
	public String saludar() {
		return "Hola desde Spring Boot";
	}
	
	@GetMapping("/saludo-personalizado")
	public String saludarPersonalizado(@RequestParam String nombre) {
	return "Hola " + nombre + ", bienvenido al curso";
	}

}
