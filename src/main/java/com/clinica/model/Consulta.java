package com.clinica.model;

// Classe Consulta (persistida usando JDBC puro)
public class Consulta {

    private Long id;
    private Long animalId;
    private String data;
    private String motivo;
    private double valor;
    private String nomeAnimal; // Usado para mostrar o nome do animal na listagem

    public Consulta() {
    }

    public Consulta(Long animalId, String data, String motivo, double valor) {
        this.animalId = animalId;
        this.data = data;
        this.motivo = motivo;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAnimalId() {
        return animalId;
    }

    public void setAnimalId(Long animalId) {
        this.animalId = animalId;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public void setNomeAnimal(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }

    @Override
    public String toString() {
        String animal = (nomeAnimal != null) ? nomeAnimal : ("Animal ID " + animalId);
        return "ID: " + id
                + " | Animal: " + animal
                + " | Data: " + data
                + " | Motivo: " + motivo
                + " | Valor: R$ " + valor;
    }
}
