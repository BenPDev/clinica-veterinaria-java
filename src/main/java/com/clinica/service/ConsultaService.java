package com.clinica.service;

import com.clinica.model.Animal;
import com.clinica.model.Consulta;
import com.clinica.repository.AnimalRepository;
import com.clinica.repository.ConsultaRepository;

import java.util.List;

// Regras de negocio para Consulta (usando polimorfismo de Animal + JDBC)
public class ConsultaService {

    private ConsultaRepository consultaRepository = new ConsultaRepository();
    private AnimalRepository animalRepository = new AnimalRepository();

    public Consulta agendar(Long animalId, String data, String motivo) {
        Animal animal = animalRepository.buscarPorId(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Animal nao encontrado com ID " + animalId);
        }
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException("A data da consulta nao pode ficar vazia.");
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new IllegalArgumentException("O motivo da consulta nao pode ficar vazio.");
        }

        // Polimorfismo: o valor varia conforme o tipo do animal (Cachorro = 120, Gato = 100)
        double valor = animal.calcularValorConsulta();

        Consulta consulta = new Consulta(animalId, data.trim(), motivo.trim(), valor);
        consultaRepository.salvar(consulta);
        return consulta;
    }

    public List<Consulta> listarTodas() {
        return consultaRepository.listarTodas();
    }

    public void atualizar(Long id, String novaData, String novoMotivo, double novoValor) {
        Consulta consulta = consultaRepository.buscarPorId(id);
        if (consulta == null) {
            throw new IllegalArgumentException("Consulta nao encontrada com ID " + id);
        }

        if (novaData != null && !novaData.trim().isEmpty()) {
            consulta.setData(novaData.trim());
        }
        if (novoMotivo != null && !novoMotivo.trim().isEmpty()) {
            consulta.setMotivo(novoMotivo.trim());
        }
        if (novoValor > 0) {
            consulta.setValor(novoValor);
        }

        consultaRepository.atualizar(consulta);
    }

    public boolean deletar(Long id) {
        return consultaRepository.deletar(id);
    }
}
