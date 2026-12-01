package com.clinica.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Classe responsavel por abrir conexoes JPA e JDBC com o banco H2
public class ConexaoBanco {

    private static final String URL = "jdbc:h2:file:./data/clinica;AUTO_SERVER=TRUE;DB_CLOSE_DELAY=-1";
    private static final String USUARIO = "sa";
    private static final String SENHA = "";

    private static EntityManagerFactory fabricaJpa;

    // Retorna um EntityManager do JPA (cria a fabrica na primeira chamada)
    public static EntityManager getEntityManager() {
        if (fabricaJpa == null || !fabricaJpa.isOpen()) {
            fabricaJpa = Persistence.createEntityManagerFactory("clinica-pu");
        }
        return fabricaJpa.createEntityManager();
    }

    // Fecha o JPA quando o programa termina
    public static void fecharJpa() {
        if (fabricaJpa != null && fabricaJpa.isOpen()) {
            fabricaJpa.close();
        }
    }

    // Retorna uma conexao JDBC pura com o mesmo banco H2
    public static Connection getConexaoJdbc() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    // Cria a tabela consultas via JDBC se ela ainda nao existir
    public static void criarTabelaConsultas() {
        String sql = "CREATE TABLE IF NOT EXISTS consultas ("
                + "id BIGINT AUTO_INCREMENT PRIMARY KEY, "
                + "animal_id BIGINT NOT NULL, "
                + "data_consulta VARCHAR(30) NOT NULL, "
                + "motivo VARCHAR(200) NOT NULL, "
                + "valor DOUBLE NOT NULL, "
                + "FOREIGN KEY (animal_id) REFERENCES animais(id) ON DELETE CASCADE"
                + ")";

        try (Connection conn = getConexaoJdbc();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela consultas: " + e.getMessage());
        }
    }
}
