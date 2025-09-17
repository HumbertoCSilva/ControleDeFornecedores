package br.com.gestao.fornecedores.service;

import br.com.gestao.fornecedores.model.Fornecedor;
import br.com.gestao.fornecedores.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorServiceImpl implements FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Override
    public List<Fornecedor> findAll() {
        return fornecedorRepository.findAll();
    }

    @Override
    public Optional<Fornecedor> findById(Long id) {
        return fornecedorRepository.findById(id);
    }

    @Override
    public Fornecedor save(Fornecedor fornecedor) {
        // Aqui você poderia adicionar lógicas de negócio antes de salvar
        return fornecedorRepository.save(fornecedor);
    }

    @Override
    public void deleteById(Long id) {
        fornecedorRepository.deleteById(id);
    }
}