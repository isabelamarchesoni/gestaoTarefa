package br.edu.fatecpg.gestao.view;

import br.edu.fatecpg.gestao.controller.TarefaController;
import br.edu.fatecpg.gestao.model.Tarefas;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            TarefaController controller = new TarefaController();
            Scanner sc = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n=== GESTÃO DE TAREFAS FATEC ===");
                System.out.println("1 - Adicionar tarefa");
                System.out.println("2 - Listar tarefas");
                System.out.println("3 - Concluir tarefa");
                System.out.println("4 - Excluir tarefa");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");
                opcao = sc.nextInt();
                sc.nextLine(); // limpar buffer

                switch(opcao) {
                    case 1:
                        System.out.print("Nome: ");
                        String nomeTarefa = sc.nextLine();
                        System.out.print("Categoria: ");
                        String categoria = sc.nextLine();
                        Boolean statusTarefa = false;
                        controller.inserirTarefa(new Tarefas(nomeTarefa ,statusTarefa));
                        break;

                    case 2:
                        System.out.print("ID da tarefa a excluir: ");
                        int idExcluir = sc.nextInt();
                        controller.deletarTarefa(idExcluir);
                        break;
                }
            } while (opcao != 0);

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



