package com.clinica.repository;

import com.clinica.model.Tutor;
import jakarta.persistence.EntityManager;

import java.util.List;

// Repositorio JPA para CRUD de Tutor
public class TutorRepository {

    public void salvar(Tutor tutor) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(tutor);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<Tutor> listarTodos() {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Tutor t ORDER BY t.id", Tutor.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Tutor buscarPorId(Long id) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            return em.find(Tutor.class, id);
        } finally {
            em.close();
        }
    }

    public void atualizar(Tutor tutor) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(tutor);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public boolean deletar(Long id) {
        EntityManager em = ConexaoBanco.getEntityManager();
        try {
            em.getTransaction().begin();
            Tutor tutor = em.find(Tutor.class, id);
            if (tutor == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(tutor);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
        }
    }
}
