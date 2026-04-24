package br.com.taskmanager.model;

import java.io.Serializable;

public class Tarefa implements Serializable {
    private static final long serialVersionUID = 1L; 
    
    private int id; // <-- NOVO ATRIBUTO
    private String titulo;
    private String descricao;
    private boolean concluida;

    // Construtor original (usado quando criamos uma tarefa nova, sem ID ainda)
    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }

    // <-- NOVO CONSTRUTOR: Usado pelo DAO quando puxar do Banco de Dados
    public Tarefa(int id, String titulo, String descricao, boolean concluida) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = concluida;
    }

    // <-- NOVOS GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }

    @Override
    public String toString() {
        String status = concluida ? "[X] Concluída" : "[ ] Pendente";
        return String.format("%s - %s: %s", status, titulo, descricao);
    }
}