package br.com.taskmanager.app;

import br.com.taskmanager.controller.TaskManager;
import br.com.taskmanager.model.Tarefa;
import br.com.taskmanager.model.TarefaPrioritaria;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int opcao = 0;

        do {
            System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
            System.out.println("1. Criar nova tarefa");
            System.out.println("2. Criar tarefa com prioridade");
            System.out.println("3. Listar tarefas");
            System.out.println("4. Marcar tarefa como concluída");
            System.out.println("5. Remover tarefa");
            System.out.println("6. Editar tarefa");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Descrição: ");
                        String desc = scanner.nextLine();
                        manager.adicionarTarefa(new Tarefa(titulo, desc));
                        break;

                    case 2:
                        System.out.print("Título: ");
                        String tPrio = scanner.nextLine();
                        System.out.print("Descrição: ");
                        String dPrio = scanner.nextLine();
                        System.out.print("Prioridade (Alta/Media/Baixa): ");
                        String prioridade = scanner.nextLine();
                        // Polimorfismo: Adicionando filha na lista da mãe
                        manager.adicionarTarefa(new TarefaPrioritaria(tPrio, dPrio, prioridade));
                        break;

                    case 3:
                        manager.listarTarefas();
                        break;

                    case 4:
                        manager.listarTarefas();
                        System.out.print("Digite o número da tarefa a concluir: ");
                        int idConcluir = scanner.nextInt();
                        manager.concluirTarefa(idConcluir);
                        break;

                    case 5:
                        manager.listarTarefas();
                        System.out.print("Digite o número da tarefa a remover: ");
                        int idRemover = scanner.nextInt();
                        manager.removerTarefa(idRemover);
                        break;

                    case 6:
                        manager.listarTarefas();
                        System.out.print("Digite o número da tarefa a editar: ");
                        int idEditar = scanner.nextInt();

                        scanner.nextLine();

                        System.out.print("Novo Título: ");
                        String novoTitulo = scanner.nextLine();

                        System.out.print("Nova Descrição: ");
                        String novaDesc = scanner.nextLine();

                        manager.editarTarefa(idEditar, novoTitulo, novaDesc);
                        break;

                    case 7:
                        System.out.println("Saindo do sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite apenas números no menu.");
                scanner.nextLine();
            }

        } while (opcao != 7);

        scanner.close();
    }
}
