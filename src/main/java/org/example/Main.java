package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Grafo<String> grafoCidades = new Grafo<>();

        try {
            File arquivoCidades = new File("src/main/java/org/example/cidades.txt");
            Scanner scan = new Scanner(arquivoCidades);

            String cidade1, cidade2;
            float distancia;
            int rotasCarregadas = 0;

            System.out.println("Carregando mapa de cidades...");

            while (scan.hasNextLine()) {
                String linha1 = scan.nextLine();
                if (linha1.trim().isEmpty()) continue;

                cidade1 = linha1.trim();

                if (scan.hasNextLine()) {
                    cidade2 = scan.nextLine().trim();
                } else
                    break;

                if (scan.hasNextLine()) {
                    distancia = Float.parseFloat(scan.nextLine().trim());
                } else
                    break;

                // garante o não direcionament!!!!
                grafoCidades.adicionarAresta(cidade1, cidade2, distancia);
                grafoCidades.adicionarAresta(cidade2, cidade1, distancia);
                rotasCarregadas++;
            }
            System.out.println("Mapa carregado com sucesso! " + rotasCarregadas + " rotas importadas.\n");

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo cidades.txt não encontrado.");
        }

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        String menu = "SISTEMA DE ROTAS E LOGÍSTICA\n" +
                "1 - Calcular menor rota (Dijkstra)\n" +
                "2 - Gerar árvore geradora mínima (Prim)\n" +
                "3 - Adicionar nova cidade\n" +
                "4 - Adicionar nova rota\n" +
                "5 - Visualizar Busca em Largura (BFS)\n" +
                "0 - Sair\n" +
                "Escolha uma opção: ";

        do {
            try {
                System.out.print(menu);
                String entrada = scanner.nextLine();

                if (entrada.trim().isEmpty()) continue;
                opcao = Integer.parseInt(entrada.trim());

                switch (opcao) {
                    case 1:
                        System.out.println("\nCONSULTA DE MENOR ROTA (DIJKSTRA)");
                        System.out.print("Cidade de Origem: ");
                        String origem = scanner.nextLine().trim();
                        System.out.print("Cidade de Destino: ");
                        String destino = scanner.nextLine().trim();

                        System.out.println("Processando...");
                        String resultadoDijkstra = grafoCidades.algoritmoDijkstra(origem, destino);
                        System.out.println("Resultado: " + resultadoDijkstra);
                        break;

                    case 2:
                        System.out.println("Gerando a árvore de menor custo total...");

                        String resultadoPrim = grafoCidades.algoritmoPrim();

                        if (resultadoPrim != null) {
                            System.out.println("Conexões da Rede Otimizada:");
                            System.out.println(resultadoPrim);
                        } else {
                            System.out.println("Erro: Grafo vazio ou desconexo.");
                        }
                        break;

                    case 3:
                        System.out.println("\nCADASTRO DE CIDADE");
                        System.out.print("Nome da nova cidade: ");
                        String novaCidade = scanner.nextLine().trim();
                        grafoCidades.adicionarVertice(novaCidade);
                        System.out.println("Cidade cadastrada com sucesso.");
                        break;

                    case 4:
                        System.out.println("\nNOVA ROTA");
                        System.out.print("Origem: ");
                        String c1 = scanner.nextLine().trim();
                        System.out.print("Destino: ");
                        String c2 = scanner.nextLine().trim();
                        System.out.print("Distância: ");
                        float dist = Float.parseFloat(scanner.nextLine().trim());

                        // garante não direcionamento
                        grafoCidades.adicionarAresta(c1, c2, dist);
                        grafoCidades.adicionarAresta(c2, c1, dist);
                        System.out.println("Rota adicionada ao grafo.");
                        break;

                    case 5:
                        System.out.println("\nLISTAGEM DOS VÉRTICES (BFS)");
                        grafoCidades.buscaEmLargura();
                        break;

                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números válidos.");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro: " + e.getMessage());
            }

        } while (opcao != 0);

    }
}