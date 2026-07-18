package com.ash.dashact3_t4.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ash.dashact3_t4.entity.Cancion;
import com.ash.dashact3_t4.service.CancionService;

@RestController
@RequestMapping("/canciones")
public class CancionController {

	private final CancionService cancionService;

	public CancionController(CancionService cancionService) {
		this.cancionService = cancionService;
	}

	@PostMapping
	public ResponseEntity<Cancion> crearCancion(@RequestBody Cancion cancion) {
		Cancion nuevaCancion = cancionService.crearCancion(cancion);
		return ResponseEntity.created(URI.create("/canciones/" + nuevaCancion.getId())).body(nuevaCancion);
	}

	@GetMapping
	public List<Cancion> obtenerTodas() {
		return cancionService.obtenerTodas();
	}

	@GetMapping("/{id}")
	public Cancion obtenerPorId(@PathVariable Long id) {
		return cancionService.obtenerPorId(id);
	}

	@PutMapping("/{id}")
	public Cancion actualizarCancion(@PathVariable Long id, @RequestBody Cancion cancion) {
		return cancionService.actualizarCancion(id, cancion);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarCancion(@PathVariable Long id) {
		cancionService.eliminarCancion(id);
		return ResponseEntity.noContent().build();
	}
}
