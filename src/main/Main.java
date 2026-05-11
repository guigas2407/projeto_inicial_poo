package main;

import models.Filme;
import models.Serie;
import services.Catalogo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();
        int opcao = -1;

        // Laço de repetição (Menu interativo)
        while (opcao != 0) {
            System.out.println("\n=== CATÁLOGO DE SÉRIES E FILMES ===");
            System.out.println("1. Adicionar Filme");
            System.out.println("2. Adicionar Série");
            System.out.println("3. Listar Mídias");
            System.out.println("4. Atualizar Mídia");
            System.out.println("5. Remover Mídia");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, digite um número válido.");
                continue;
            }

            // Estrutura Condicional Switch
            switch (opcao) {
                case 1:
                    System.out.print("Título do Filme: ");
                    String tituloFilme = scanner.nextLine();
                    int anoFilme = lerAno(scanner);
                    System.out.print("Diretor: ");
                    String diretor = scanner.nextLine();
                    
                    // Validação básica
                    if (!tituloFilme.trim().isEmpty() && !diretor.trim().isEmpty()) {
                        catalogo.adicionarMidia(new Filme(tituloFilme, anoFilme, diretor));
                    } else {
                        System.out.println("❌ Erro: Título e Diretor não podem ser vazios.");
                    }
                    break;

                case 2:
                    System.out.print("Título da Série: ");
                    String tituloSerie = scanner.nextLine();
                    int anoSerie = lerAno(scanner);
                    System.out.print("Número de Temporadas: ");
                    int temporadas = Integer.parseInt(scanner.nextLine());

                    if (!tituloSerie.trim().isEmpty() && temporadas > 0) {
                        catalogo.adicionarMidia(new Serie(tituloSerie, anoSerie, temporadas));
                    } else {
                        System.out.println("❌ Erro: Título inválido ou temporadas menores que 1.");
                    }
                    break;

                case 3:
                    catalogo.listarMidias();
                    break;

                case 4:
                    System.out.print("Digite o ID da mídia que deseja atualizar: ");
                    int idAtualizar = Integer.parseInt(scanner.nextLine());
                    System.out.print("Novo Título: ");
                    String novoTitulo = scanner.nextLine();
                    int novoAno = lerAno(scanner);
                    catalogo.atualizarMidia(idAtualizar, novoTitulo, novoAno);
                    break;

                case 5:
                    System.out.print("Digite o ID da mídia que deseja remover: ");
                    int idRemover = Integer.parseInt(scanner.nextLine());
                    catalogo.removerMidia(idRemover);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema... Até logo!");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
        scanner.close();
    }

    // Função modular para validação e leitura do ano
    private static int lerAno(Scanner scanner) {
        int ano = 0;
        while (true) {
            System.out.print("Ano de Lançamento: ");
            try {
                ano = Integer.parseInt(scanner.nextLine());
                if (ano > 1800 && ano <= 2100) { // Validação básica
                    break;
                } else {
                    System.out.println("❌ Ano irreal. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite apenas números para o ano.");
            }
        }
        return ano;
    }
}