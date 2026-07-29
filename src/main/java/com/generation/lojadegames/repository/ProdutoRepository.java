package com.generation.lojadegames.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojadegames.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	public List<Produto> findAllByNomeContainingIgnoreCase(String nome);
	// SELECT * FROM tb_produtos WHERE nome LIKE "%?%" onde esta o ? na variavel
	// nome

	// Consultas extras
	/*
	 * *Método Personalizado: Busca Todos os produtos cujo preço seja maior do que
	 * um valor digitado ordenado pelo preço em ordem crescente Seria o equivalente
	 * a : MySQL: select * from tb_produtos where preco > preco order by preco;
	 */
	public List<Produto> findAllByPrecoGreaterThanOrderByPreco(BigDecimal preco);

	/*
	 * *Método Personalizado: Busca Todos os produtos cujo preço seja menor do que
	 * um valor digitado ordenado pelo preço em ordem descrescente Seria o
	 * equivalente a : MySQL: select * from tb_produtos where preco < preco order by
	 * preco desc;
	 */
	public List<Produto> findAllByPrecoLessThanOrderByPrecoDesc(BigDecimal preco);
}
