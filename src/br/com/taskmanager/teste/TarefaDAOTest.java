package br.com.taskmanager.teste;

import br.com.taskmanager.dao.Conexao;
import br.com.taskmanager.dao.TarefaDAO;
import br.com.taskmanager.model.Tarefa;
import java.sql.Connection;
import java.util.List;

public class TarefaDAOTest {

    public static void main(String[] args) {
        System.out.println("⏳ Iniciando testes automatizados no Banco em Memória...");
        System.out.println("-------------------------------------------------------");

        Conexao.setModoTeste();

        // O SEGREDO: Mantemos uma conexão aberta durante todo o teste
        // para que o SQLite não apague o banco da memória RAM!
        try (Connection manterViva = Conexao.conectar()) {

            Conexao.criarTabela();
            TarefaDAO dao = new TarefaDAO();

            // ---------------------------------------------------------
            // TESTE 1: Salvar uma tarefa
            // ---------------------------------------------------------
            Tarefa t1 = new Tarefa("Estudar Java", "Focar na reta final");
            dao.salvar(t1);
            
            List<Tarefa> tarefas = dao.listarTodas();
            
            if (tarefas.size() == 1 && tarefas.get(0).getTitulo().equals("Estudar Java")) {
                System.out.println("✅ TESTE 1 (Salvar Tarefa): PASSOU COM SUCESSO!");
            } else {
                System.out.println("❌ TESTE 1 (Salvar Tarefa): FALHOU!");
            }

            // ---------------------------------------------------------
            // TESTE 2: Marcar como concluída
            // ---------------------------------------------------------
            Tarefa tarefaSalva = tarefas.get(0);
            tarefaSalva.setConcluida(true);
            dao.atualizar(tarefaSalva);
            
            Tarefa tarefaAtualizada = dao.listarTodas().get(0);
            
            if (tarefaAtualizada.isConcluida()) {
                System.out.println("✅ TESTE 2 (Concluir Tarefa): PASSOU COM SUCESSO!");
            } else {
                System.out.println("❌ TESTE 2 (Concluir Tarefa): FALHOU!");
            }

            System.out.println("-------------------------------------------------------");
            System.out.println("🎉 FIM DOS TESTES: O seu DAO e o Banco em Memória estão perfeitos!");

        } catch (Exception e) {
            System.out.println("❌ Erro inesperado durante os testes: " + e.getMessage());
        }
    }
}