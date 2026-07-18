package com.ash.dashact3_t4.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ash.dashact3_t4.entity.Cancion;
import com.ash.dashact3_t4.entity.Categoria;
import com.ash.dashact3_t4.service.CancionService;
import com.ash.dashact3_t4.service.CategoriaService;

@Controller
@RequestMapping("/web")
public class VistaController {

	private final CancionService cancionService;
	private final CategoriaService categoriaService;

	public VistaController(CancionService cancionService, CategoriaService categoriaService) {
		this.cancionService = cancionService;
		this.categoriaService = categoriaService;
	}

	@GetMapping
	public String inicio() {
		return "redirect:/web/canciones";
	}

	@GetMapping("/canciones")
	public String mostrarCanciones(Model model) {
		model.addAttribute("canciones", cancionService.obtenerTodas());
		return "canciones/lista";
	}

	@GetMapping("/canciones/nueva")
	public String mostrarFormularioNuevaCancion(Model model) {
		cargarFormularioCancion(model, nuevaCancion(), "Crear cancion");
		return "canciones/formulario";
	}

	@PostMapping("/canciones")
	public String crearCancion(@ModelAttribute Cancion cancion) {
		cancionService.crearCancion(cancion);
		return "redirect:/web/canciones";
	}

	@GetMapping("/canciones/editar/{id}")
	public String mostrarFormularioEditarCancion(@PathVariable Long id, Model model) {
		cargarFormularioCancion(model, cancionService.obtenerPorId(id), "Editar cancion");
		return "canciones/formulario";
	}

	@PostMapping("/canciones/{id}")
	public String actualizarCancion(@PathVariable Long id, @ModelAttribute Cancion cancion) {
		cancionService.actualizarCancion(id, cancion);
		return "redirect:/web/canciones";
	}

	@PostMapping("/canciones/{id}/eliminar")
	public String eliminarCancion(@PathVariable Long id) {
		cancionService.eliminarCancion(id);
		return "redirect:/web/canciones";
	}

	@GetMapping("/categorias")
	public String mostrarCategorias(Model model) {
		model.addAttribute("categorias", categoriaService.obtenerTodas());
		model.addAttribute("categoria", new Categoria());
		return "categorias/lista";
	}

	@PostMapping("/categorias")
	public String crearCategoria(@ModelAttribute Categoria categoria) {
		categoriaService.crearCategoria(categoria);
		return "redirect:/web/categorias";
	}

	private void cargarFormularioCancion(Model model, Cancion cancion, String titulo) {
		List<Categoria> categorias = categoriaService.obtenerTodas();
		model.addAttribute("cancion", cancion);
		model.addAttribute("categorias", categorias);
		model.addAttribute("titulo", titulo);
		model.addAttribute("sinCategorias", categorias.isEmpty());
	}

	private Cancion nuevaCancion() {
		Cancion cancion = new Cancion();
		cancion.setCategoria(new Categoria());
		return cancion;
	}
}
