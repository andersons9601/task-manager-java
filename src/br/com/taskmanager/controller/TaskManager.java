package br.com.taskmanager.controller;

import br.com.taskmanager.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    // Lista genérica que aceita tanto Tarefa quanto TarefaPrioritaria (Polimorfismo)
    private List<Tarefa> tarefas;

    public TaskManager() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada com sucesso!");
    }

    public void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            System.out.println("\n--- LISTA DE TAREFAS ---");
            for (int i = 0; i < tarefas.size(); i++) {
                // O método toString() correto será chamado dependendo do objeto (Polimorfismo)
                System.out.println((i + 1) + ". " + tarefas.get(i));
            }
        }
    }

    public void concluirTarefa(int indice) {
        if (indiceValido(indice)) {
            Tarefa t = tarefas.get(indice - 1);
            t.setConcluida(true);
            System.out.println("Tarefa marcada como concluída!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void removerTarefa(int indice) {
        if (indiceValido(indice)) {
            tarefas.remove(indice - 1);
            System.out.println("Tarefa removida com sucesso!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

  public void editarTarefa(int indice, String novoTitulo, String novaDescricao) {
        if (indiceValido(indice)) {
            // Pega a tarefa original da lista (referência)
            Tarefa tarefa = tarefas.get(indice - 1);
            
            // Atualiza os valores dela
            tarefa.setTitulo(novoTitulo);
            tarefa.setDescricao(novaDescricao);
            
            System.out.println("✅ Tarefa editada com sucesso!");
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }

    // Método auxiliar privado para validar o índice
    private boolean indiceValido(int indice) {
        return indice > 0 && indice <= tarefas.size();
    }
}