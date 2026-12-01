package com.clinica.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

// Heranca: Gato herda atributos e metodos de Animal
@Entity
@DiscriminatorValue("GATO")
public class Gato extends Animal {

    private String cor;

    public Gato() {
    }

    public Gato(String nome, int idade, Tutor tutor, String cor) {
        super(nome, idade, tutor);
        this.cor = cor;
    }

    @Override
    public double calcularValorConsulta() {
        return 100.0;
    }

    @Override
    public String getTipo() {
        return "Gato";
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cor: " + cor;
    }
}
