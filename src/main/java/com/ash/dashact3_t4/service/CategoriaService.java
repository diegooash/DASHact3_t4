package com.ash.dashact3_t4.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ash.dashact3_t4.entity.Categoria;
import com.ash.dashact3_t4.repository.CategoriaRepository;

@Service
public class CategoriaService {

	private final CategoriaRepository categoriaRepository;

	public CategoriaService(CategoriaRepository categoriaRepository) {
		this.categoriaRepository = categoriaRepository;
	}

	public List<Categoria> obtenerTodas() {
		return categoriaRepository.findAll();
	}

	public Categoria crearCategoria(Categoria categoria) {
		categoria.setId(null);
		return categoriaRepository.save(categoria);
	}
}
