package com.clinica.repository;

import com.clinica.model.Consulta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// Repositorio JDBC puro para CRUD completo de Consulta
public class ConsultaRepository {

    public void salvar(Consulta consulta) {
        String sql = "INSERT INTO consultas (animal_id, data_consulta, motivo, valor) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConexaoJdbc();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, consulta.getAnimalId());
            ps.setString(2, consulta.getData());
            ps.setString(3, consulta.getMotivo());
            ps.setDouble(4, consulta.getValor());
            ps.executeUpdate();

            ResultSet chaves = ps.getGeneratedKeys();
            if (chaves.next()) {
                consulta.setId(chaves.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar consulta no JDBC: " + e.getMessage());
        }
    }

    public List<Consulta> listarTodas() {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.animal_id, c.data_consulta, c.motivo, c.valor, a.nome AS nome_animal "
                + "FROM consultas c "
                + "JOIN animais a ON c.animal_id = a.id "
                + "ORDER BY c.id";

        try (Connection conn = ConexaoBanco.getConexaoJdbc();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Consulta c = new Consulta();
                c.setId(rs.getLong("id"));
                c.setAnimalId(rs.getLong("animal_id"));
                c.setData(rs.getString("data_consulta"));
                c.setMotivo(rs.getString("motivo"));
                c.setValor(rs.getDouble("valor"));
                c.setNomeAnimal(rs.getString("nome_animal"));
                lista.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar consultas no JDBC: " + e.getMessage());
        }
        return lista;
    }

    public Consulta buscarPorId(Long id) {
        String sql = "SELECT c.id, c.animal_id, c.data_consulta, c.motivo, c.valor, a.nome AS nome_animal "
                + "FROM consultas c "
                + "JOIN animais a ON c.animal_id = a.id "
                + "WHERE c.id = ?";

        try (Connection conn = ConexaoBanco.getConexaoJdbc();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Consulta c = new Consulta();
                c.setId(rs.getLong("id"));
                c.setAnimalId(rs.getLong("animal_id"));
                c.setData(rs.getString("data_consulta"));
                c.setMotivo(rs.getString("motivo"));
                c.setValor(rs.getDouble("valor"));
                c.setNomeAnimal(rs.getString("nome_animal"));
                return c;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar consulta no JDBC: " + e.getMessage());
        }
        return null;
    }

    public boolean atualizar(Consulta consulta) {
        String sql = "UPDATE consultas SET data_consulta = ?, motivo = ?, valor = ? WHERE id = ?";

        try (Connection conn = ConexaoBanco.getConexaoJdbc();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, consulta.getData());
            ps.setString(2, consulta.getMotivo());
            ps.setDouble(3, consulta.getValor());
            ps.setLong(4, consulta.getId());

            int linhasAfetadas = ps.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar consulta no JDBC: " + e.getMessage());
        }
    }

    public boolean deletar(Long id) {
        String sql = "DELETE FROM consultas WHERE id = ?";

        try (Connection conn = ConexaoBanco.getConexaoJdbc();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int linhasAfetadas = ps.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar consulta no JDBC: " + e.getMessage());
        }
    }
}
