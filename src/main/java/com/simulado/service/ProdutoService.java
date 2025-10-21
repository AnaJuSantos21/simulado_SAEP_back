package com.simulado.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.simulado.entity.Produto;
import com.simulado.repository.ProdutoRepository;

@Service
public class ProdutoService {
private final ProdutoRepository produtoRepository;
	
	@Autowired
	public ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	public List<Produto> buscaTodosProdutos() { //get
		return produtoRepository.findAll();
	}
	public Produto buscaProdutoId(Long id) { //get by id
		Optional <Produto> Produto = produtoRepository.findById(id);
		return Produto.orElse(null);
	}
	public Produto salvaProduto(Produto Produto) { //post
		return produtoRepository.save(Produto);
	}
	public Produto alterarProduto(Long id, Produto alterarP) {  //put
		Optional <Produto> existeProduto = produtoRepository.findById(id);
		if (existeProduto.isPresent()) {
			alterarP.setId(id);
			return produtoRepository.save(alterarP);
		}
		return null;
	}
	public boolean apagarProduto(Long id) { //delete
		Optional <Produto> existeProduto = produtoRepository.findById(id);
		if (existeProduto.isPresent()) {
			produtoRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
