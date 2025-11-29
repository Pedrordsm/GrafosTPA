package org.example;

import java.util.ArrayList;

public class Grafo<T> {
    private ArrayList<Aresta<T>> arestas;
    private ArrayList<Vertice<T>> vertices;

    public Grafo() {
        this.arestas = new ArrayList<Aresta<T>>();
        this.vertices = new ArrayList<Vertice<T>>();
    }

    public Vertice<T> adicionarVertice(T valor) {
        Vertice<T> novo = new Vertice<T>(valor);
        boolean have = false;

        // Verifica se ja existe este elemento na lista, caso exista, NAO ADICIONA.
        for (Vertice<T> v : this.vertices){
            if(v.getValor().equals(valor)) {
                have = true;
                break;
            }
        }

        // Se nao tem, adicione
        if(!have) {
            this.vertices.add(novo);
        }

        return novo;
    }

    private Vertice<T> obterVertice(T valor) {
        Vertice<T> v;
        for(int i=0; i < this.vertices.size(); i++){
            v = this.vertices.get(i);
            if(v.getValor().equals(valor)){
                return v;
            }
        }
        return null;
    }

    public void adicionarAresta(T origem, T destino, float peso){
        Vertice<T> verticeOrigem, verticeDestino;
        Aresta<T> novaAresta;

        verticeOrigem = obterVertice(origem);
        if (verticeOrigem == null){
            verticeOrigem = adicionarVertice(origem);
        }
        verticeDestino = obterVertice(destino);
        if (verticeDestino == null){
            verticeDestino = adicionarVertice(destino);
        }

        novaAresta = new Aresta<T>(verticeOrigem, verticeDestino, peso);
        this.arestas.add(novaAresta);
    }
}