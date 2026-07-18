package com.ash.dashact3_t4.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ash.dashact3_t4.entity.Cancion;
import com.ash.dashact3_t4.entity.Categoria;
import com.ash.dashact3_t4.exception.BadRequestException;
import com.ash.dashact3_t4.exception.ResourceNotFoundException;
import com.ash.dashact3_t4.repository.CancionRepository;
import com.ash.dashact3_t4.repository.CategoriaRepository;

@Service
public class CancionService {

	private final CancionRepository cancionRepository;
	private final CategoriaRepository categoriaRepository;

	public CancionService(CancionRepository cancionRepository, CategoriaRepository categoriaRepository) {
		this.cancionRepository = cancionRepository;
		this.categoriaRepository = categoriaRepository;
	}

	public Cancion crearCancion(Cancion cancion) {
		Categoria categoria = obtenerCategoriaDesdeCancion(cancion);
		cancion.setId(null);
		cancion.setCategoria(categoria);
		return cancionRepository.save(cancion);
	}

	public List<Cancion> obtenerTodas() {
		return cancionRepository.findAll();
	}

	public Cancion obtenerPorId(Long id) {
		return cancionRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Cancion no encontrada con id: " + id));
	}

	public Cancion actualizarCancion(Long id, Cancion datosCancion) {
		Cancion cancionExistente = obtenerPorId(id);
		Categoria categoria = obtenerCategoriaDesdeCancion(datosCancion);

		cancionExistente.setNombre(datosCancion.getNombre());
		cancionExistente.setArtista(datosCancion.getArtista());
		cancionExistente.setCategoria(categoria);

		return cancionRepository.save(cancionExistente);
	}

	public void eliminarCancion(Long id) {
		Cancion cancion = obtenerPorId(id);
		cancionRepository.delete(cancion);
	}

	private Categoria obtenerCategoriaDesdeCancion(Cancion cancion) {
		if (cancion.getCategoria() == null || cancion.getCategoria().getId() == null) {
			throw new BadRequestException("Debes enviar el id de una categoria existente.");
		}

		Long categoriaId = cancion.getCategoria().getId();
		return categoriaRepository.findById(categoriaId)
			.orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada con id: " + categoriaId));
	}
}
