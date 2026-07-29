package com.generation.lojadegames.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojadegames.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

	public List<Categoria> findAllByTipoContainingIgnoreCase(String tipo);
	// Observe que foi criada uma Query Method para buscar temas pela descrição,
	// conforme detalhado abaixo:
	// SELECT * FROM tb_categorias WHERE tipo LIKE "%?%" onde esta o ? na variavel
	// tipo
}
