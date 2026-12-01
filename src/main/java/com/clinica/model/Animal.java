package com.clinica.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Classe abstrata Animal (Abstracao, Heranca e Polimorfismo)
@Entity
@Table(name = "animais")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo")
public abstract class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int idade;

    @ManyToOne
    @JoinColumn(name = "tutor_id", nullable = false)
    private Tutor tutor;

    public Animal() {
    }

    public Animal(String nome, int idade, Tutor tutor) {
        this.nome = nome;
        this.idade = idade;
        this.tutor = tutor;
    }

    // Metodos abstratos para aplicar polimorfismo nas classes filhas
    public abstract double calcularValorConsulta();

    public abstract String getTipo();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    @Override
    public String toString() {
        String nomeTutor = (tutor != null) ? tutor.getNome() : "Sem tutor";
        return "ID: " + id
                + " | Tipo: " + getTipo()
                + " | Nome: " + nome
                + " | Idade: " + idade + " anos"
                + " | Tutor: " + nomeTutor
                + " | Valor Consulta: R$ " + calcularValorConsulta();
    }
}
