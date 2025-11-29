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

    private ArrayList<Aresta<T>> algoritmoPrim() {


        // Verifica se a lista de vertices esta vazia (return null se está)
        if(this.vertices.isEmpty()) return null;

        // Lista que armazena vertices já visitados
        ArrayList<T> visitados = new ArrayList<T>();

        // Lista que armazena a arvore geradora mínima, ou seja, a resposta do algoritmo
        ArrayList<Aresta<T>> arvoreGMin = new ArrayList<Aresta<T>>();

        // Lista que irá armazenar as arestas conectadas ao vértice atual e anteriores.
        ArrayList<Aresta<T>> arestasPeso = new ArrayList<>();

        // Veriavel que armazena o vértice atual, inicializada com o primeiro vértice da lista.
        Vertice<T> verticeAtual = this.vertices.getFirst();

        // Adiciona o vértice atual a lista dos vértices já visitados por este algoritmo.
        visitados.add(verticeAtual.getValor());

        // Loop para rodar enquanto não visitar-mos todos os vértices.
        while(visitados.size() < this.vertices.size()) {


            // Para cada aresta na lista de arestas do grafo
            for(Aresta<T> a : this.arestas) {
                // Verifique se a origem da aresta (a) é o vértice atual.
                // Se sim, adicione esta arestas na lista de arestasPeso, que será utilizada para comprarar os pesos das arestas que tem o vértice atual como origem.
                if(a.getOrigem().getValor().equals(verticeAtual.getValor())) arestasPeso.add(a);
            }

            // Variável menorPeso
            float menorPeso = 9999.9f;
            // Variável menorAresta que conterá a aresta de menor peso (caminho, comprimento...)
            Aresta<T> menorAresta = null;
            // para cada aresta da lista de arestasPeso
            for(Aresta<T> a : arestasPeso) {
                // Verifique se o peso da aresta atual (a) é menor que o menor peso
                // E se o esta aresta não está indo para um vértice já visitado.
                // Caso verdade, o peso da aresta atual virá o menor peso e a menor aresta se torna a aresta atual.
                if(a.getPeso() < menorPeso && !visitados.contains(a.getDestino().getValor())) {
                    menorPeso = a.getPeso();
                    menorAresta = a;
                }
            }

            // Se a menor aresta nao for null, esta tudo correto...
            if(menorAresta != null) {
                // Passando para o próximo nó, ou seja, o vértice Atual agora se torna o destino da menor aresta que foi definido anteriormente.
                verticeAtual = menorAresta.getDestino();

                // Adiciona o vértice atual como visitado.
                visitados.add(verticeAtual.getValor());

                // Adiciona a menor aresta como uma parte da resposta que está sendo montada.
                arvoreGMin.add(menorAresta);

                // Elimina a aresta que ja foi para a resposta.
                arestasPeso.remove(menorAresta);
            } else {
                // Nao foi definida uma aresta de menor tamanho, ou seja, algo deu errado!!!
                return null;
            }

        }

        return arvoreGMin;
    }


}