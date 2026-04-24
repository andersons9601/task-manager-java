package br.com.taskmanager.model;

// Herança: TarefaPrioritaria "é uma" Tarefa
public class TarefaPrioritaria extends Tarefa {
    private String prioridade; // Alta, Média, Baixa

    public TarefaPrioritaria(String titulo, String descricao, String prioridade) {
        super(titulo, descricao); // Chama o construtor da classe pai
        this.prioridade = prioridade;
    }

    // Polimorfismo: Sobrescrita do método toString para incluir a prioridade
    @Override
    public String toString() {
        return super.toString() + " [Prioridade: " + prioridade.toUpperCase() + "]";
    }
}