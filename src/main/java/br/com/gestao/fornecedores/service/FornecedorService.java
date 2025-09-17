package br.com.gestao.fornecedores.service;

import br.com.gestao.fornecedores.model.Fornecedor;
import java.util.List;
import java.util.Optional;

public interface FornecedorService {
    List<Fornecedor> findAll();
    Optional<Fornecedor> findById(Long id);
    Fornecedor save(Fornecedor fornecedor);
    void deleteById(Long id);
}