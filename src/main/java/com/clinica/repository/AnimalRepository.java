package com.clinica.repository;

import com.clinica.model.Animal;
import jakarta.persistence.EntityManager;

import java.util.List;

// Repositorio JPA para CRUD de Animal (Cachorro e Gato)
public class AnimalRepository {

    public void salvar(Animal animal) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(animal);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<Animal> listarTodos() {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Animal a ORDER BY a.id", Animal.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Animal buscarPorId(Long id) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            return em.find(Animal.class, id);
        } finally {
            em.close();
        }
    }

    public boolean deletar(Long id) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            em.getTransaction().begin();
            Animal animal = em.find(Animal.class, id);
            if (animal == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(animal);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
        }
    }
}
