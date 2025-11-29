package org.example;

import org.example.Grafo;

public class Main {
    public static void main(String[] args) {


        Grafo<String> grafoCidades = new Grafo<>();

        System.out.println("--- Adicionando Vértices Manualmente ---");
        grafoCidades.adicionarVertice("Belo Horizonte");
        System.out.println("Vértice BH adicionado.");

        System.out.println("\n--- Adicionando Arestas (Conexões) ---");

        grafoCidades.adicionarAresta("Belo Horizonte", "São Paulo", 586.5f);
        System.out.println("Aresta criada: BH -> SP");

        grafoCidades.adicionarAresta("Brasília", "Salvador", 1446.0f);
        System.out.println("Aresta criada: Brasília -> Salvador");

        System.out.println("\nGrafo populado com sucesso!");

    }
}