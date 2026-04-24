package br.com.taskmanager.dao;

import br.com.taskmanager.model.Tarefa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO implements IGenericDAO<Tarefa> {

    // CREATE (Inserir)
    public void salvar(Tarefa tarefa) {
        String sql = "INSERT INTO tarefas (titulo, descricao, concluida) VALUES (?, ?, ?)";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.isConcluida());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao salvar tarefa: " + e.getMessage());
        }
    }

    // READ (Ler todas)
    public List<Tarefa> listarTodas() {
        List<Tarefa> tarefas = new ArrayList<>();
        String sql = "SELECT * FROM tarefas";
        
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Tarefa t = new Tarefa(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBoolean("concluida")
                );
                tarefas.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erro ao listar tarefas: " + e.getMessage());
        }
        return tarefas;
    }

    // UPDATE (Atualizar)
    public void atualizar(Tarefa tarefa) {
        String sql = "UPDATE tarefas SET titulo = ?, descricao = ?, concluida = ? WHERE id = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.isConcluida());
            stmt.setInt(4, tarefa.getId()); // O ID é fundamental aqui!
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao atualizar tarefa: " + e.getMessage());
        }
    }

    // DELETE (Remover)
    public void remover(int id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao remover tarefa: " + e.getMessage());
        }
    }
}