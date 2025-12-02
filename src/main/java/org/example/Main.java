package org.example;

import org.example.Grafo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Grafo<String> grafoCidades = new Grafo<>();
        try{
            String cidade1;
            String cidade2;
            float peso;
            File arquivoTestes = new File("cidades.txt");
            Scanner scan = new Scanner(arquivoTestes);
            while (scan.hasNextLine()){
                cidade1 = scan.nextLine().trim();
                cidade2 = scan.nextLine().trim();
                peso = Float.parseFloat(scan.nextLine().trim());
                grafoCidades.adicionarAresta(cidade1, cidade2, peso);
            }
            scan.close();
        }catch ( FileNotFoundException e ){
            System.out.println("Erro ao carregar arquivo de teste");
        }

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        String menu = "App grafos:\n" +
                "0 - Encerrar programa" +
                "1 - Adicionar Vertice.\n"+
                "2 - Adicionar Aresta.\n" +
                "3 - Verificar Dijkstra.\n"+
                "4 - Verificar Prim. ";

            do {
                try{
                    System.out.println(menu);
                    opcao = Integer.parseInt(scanner.nextLine().trim());

                    if (opcao == 1){
                        System.out.println("Digite o nome da cidade a ser adicionada:");
                        String nomeCidade = scanner.nextLine().trim();
                        grafoCidades.adicionarVertice(nomeCidade);
                    }
                    if (opcao == 2){
                        System.out.println("Adicionando nova aresta ao Grafo.\nDigite o nome da cidade de origem:");
                        String nomeCidadeOrigem = scanner.nextLine().trim();
                        System.out.println("Digite o nome da cidade de destino:");
                        String nomeCidadeDestino = scanner.nextLine().trim();
                        System.out.println("Digite a distancia entre as cidades:");
                        float distancia = Float.parseFloat(scanner.nextLine().trim());
                        grafoCidades.adicionarAresta( nomeCidadeOrigem, nomeCidadeDestino , distancia );
                    }
                    if (opcao == 3) {
                        System.out.println("Digite o nome da cidade de origem:");
                        String nomeCidadeOrigem = scanner.nextLine().trim();
                        System.out.println("Digite o nome da cidade de destino:");
                        String nomeCidadeDestino = scanner.nextLine().trim();
                        System.out.println( grafoCidades.algoritmoDijkstra( nomeCidadeOrigem, nomeCidadeDestino ) );



                    }
                    if (opcao == 4){
                        System.out.println(grafoCidades.algoritmoPrim());
                    }
                } catch (Exception e){
                System.out.println("Erro ao executar o menu");
            }
            }while (opcao!=0);

        System.out.println("--- Adicionando Vértices Manualmente ---");
        grafoCidades.adicionarVertice("Belo Horizonte");
        System.out.println("Vértice BH adicionado.");

        System.out.println("\n--- Adicionando Arestas (Conexões) ---");

        grafoCidades.adicionarAresta("Belo Horizonte", "São Paulo", 586.5f);
        System.out.println("Aresta criada: BH -> SP");

        grafoCidades.adicionarAresta("São Paulo", "Brasília", 586.5f);
        grafoCidades.adicionarAresta("Brasília", "Salvador", 1446.0f);
        System.out.println("Aresta criada: Brasília -> Salvador");

        System.out.println("\nGrafo populado com sucesso!");

        System.out.println(grafoCidades.algoritmoDijkstra("Belo Horizonte", "São Paulo"));
        System.out.println(grafoCidades.algoritmoDijkstra("Brasília", "Salvador"));
        System.out.println(grafoCidades.algoritmoDijkstra("Belo Horizonte", "Brasília"));

        grafoCidades.adicionarAresta("1" , "2" , 7f);
        grafoCidades.adicionarAresta("1" , "6" , 10f);
        grafoCidades.adicionarAresta("6" , "5" , 17f);
        grafoCidades.adicionarAresta("6" , "4" , 3f);
        grafoCidades.adicionarAresta("5" , "7" , 8f);
        grafoCidades.adicionarAresta("2" , "8" , 3f);
        grafoCidades.adicionarAresta("1" , "7" , 15f);
        grafoCidades.adicionarAresta("8" , "7" , 1f);
        grafoCidades.adicionarAresta("4" , "3" , 11f);
        grafoCidades.adicionarAresta("3" , "8" , 4f);
        grafoCidades.adicionarAresta("4" , "9" , 2f);
        grafoCidades.adicionarAresta("5" , "9" , 5f);
        grafoCidades.adicionarAresta("7" , "5" , 8f);
        grafoCidades.adicionarAresta("8" , "3" , 4f);
        grafoCidades.adicionarAresta("13" , "14" , 12f);
        grafoCidades.adicionarAresta("9" , "13" , 5f);

        System.out.println(grafoCidades.algoritmoDijkstra("1", "14"));

    }
}