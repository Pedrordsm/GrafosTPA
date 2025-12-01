package org.example;

import org.example.Grafo;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {


        Grafo<String> grafoCidades = new Grafo<>();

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

        System.out.println(grafoCidades.algoritmoDijkstra("1", "3"));


    }
}