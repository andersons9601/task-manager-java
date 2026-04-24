package br.com.taskmanager.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    
    private static String url = "jdbc:sqlite:banco_tarefas.db";

    public static void setModoTeste() {
        // O "shared" avisa o SQLite para compartilhar a memória e não criar um banco novo do zero
        url = "jdbc:sqlite:file:memdb1?mode=memory&cache=shared";
    }

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(url); 
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar com o banco de dados: " + e.getMessage());
            return null;
        }
    }

    public static void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS tarefas (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "titulo VARCHAR(100) NOT NULL, " +
                     "descricao TEXT, " +
                     "concluida BOOLEAN DEFAULT 0" +
                     ");";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Tabela 'tarefas' verificada/criada com sucesso no SQLite!");
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao criar a tabela: " + e.getMessage());
        }
    }
}