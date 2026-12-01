package com.clinica.service;

import com.clinica.model.Tutor;
import com.clinica.repository.TutorRepository;

import java.util.List;

// Regras de negocio para Tutor
public class TutorService {

    private TutorRepository repository = new TutorRepository();

    public void cadastrar(String nome, String cpf, String telefone) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do tutor nao pode ficar vazio.");
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF do tutor nao pode ficar vazio.");
        }
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone do tutor nao pode ficar vazio.");
        }

        Tutor tutor = new Tutor(nome.trim(), cpf.trim(), telefone.trim());
        repository.salvar(tutor);
    }

    public List<Tutor> listarTodos() {
        return repository.listarTodos();
    }

    public void atualizar(Long id, String novoNome, String novoCpf, String novoTelefone) {
        Tutor tutor = repository.buscarPorId(id);
        if (tutor == null) {
            throw new IllegalArgumentException("Tutor nao encontrado com ID " + id);
        }
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            tutor.setNome(novoNome.trim());
        }
        if (novoCpf != null && !novoCpf.trim().isEmpty()) {
            tutor.setCpf(novoCpf.trim());
        }
        if (novoTelefone != null && !novoTelefone.trim().isEmpty()) {
            tutor.setTelefone(novoTelefone.trim());
        }
        repository.atualizar(tutor);
    }

    public boolean deletar(Long id) {
        return repository.deletar(id);
    }
}
