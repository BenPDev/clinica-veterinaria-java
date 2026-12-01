package com.clinica.service;

import com.clinica.model.Animal;
import com.clinica.model.Cachorro;
import com.clinica.model.Gato;
import com.clinica.model.Tutor;
import com.clinica.repository.AnimalRepository;
import com.clinica.repository.TutorRepository;

import java.util.List;

// Regras de negocio para Animal
public class AnimalService {

    private AnimalRepository animalRepository = new AnimalRepository();
    private TutorRepository tutorRepository = new TutorRepository();

    public void cadastrarCachorro(Long tutorId, String nome, int idade, String raca) {
        Tutor tutor = tutorRepository.buscarPorId(tutorId);
        if (tutor == null) {
            throw new IllegalArgumentException("Tutor nao encontrado com ID " + tutorId);
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do animal nao pode ficar vazio.");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("A idade nao pode ser negativa.");
        }

        Cachorro cachorro = new Cachorro(nome.trim(), idade, tutor, raca);
        animalRepository.salvar(cachorro);
    }

    public void cadastrarGato(Long tutorId, String nome, int idade, String cor) {
        Tutor tutor = tutorRepository.buscarPorId(tutorId);
        if (tutor == null) {
            throw new IllegalArgumentException("Tutor nao encontrado com ID " + tutorId);
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do animal nao pode ficar vazio.");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("A idade nao pode ser negativa.");
        }

        Gato gato = new Gato(nome.trim(), idade, tutor, cor);
        animalRepository.salvar(gato);
    }

    public List<Animal> listarTodos() {
        return animalRepository.listarTodos();
    }

    public boolean deletar(Long id) {
        return animalRepository.deletar(id);
    }
}
