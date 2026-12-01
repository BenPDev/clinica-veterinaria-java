package com.clinica.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

// Heranca: Cachorro herda atributos e metodos de Animal
@Entity
@DiscriminatorValue("CACHORRO")
public class Cachorro extends Animal {

    private String raca;

    public Cachorro() {
    }

    public Cachorro(String nome, int idade, Tutor tutor, String raca) {
        super(nome, idade, tutor);
        this.raca = raca;
    }

    @Override
    public double calcularValorConsulta() {
        return 120.0;
    }

    @Override
    public String getTipo() {
        return "Cachorro";
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    @Override
    public String toString() {
        return super.toString() + " | Raca: " + raca;
    }
}
