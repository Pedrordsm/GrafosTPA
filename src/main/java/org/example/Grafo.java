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
        for (Vertice<T> v : this.vertices) {
            if (v.getValor().equals(valor)) {
                have = true;
                break;
            }
        }

        // Se nao tem, adicione
        if (!have) {
            this.vertices.add(novo);
        }

        return novo;
    }

    private Vertice<T> obterVertice(T valor) {
        Vertice<T> v;
        for (int i = 0; i < this.vertices.size(); i++) {
            v = this.vertices.get(i);
            if (v.getValor().equals(valor)) {
                return v;
            }
        }
        //não achou
        return null;
    }

    public void adicionarAresta(T origem, T destino, float peso) {
        Vertice<T> verticeOrigem, verticeDestino;
        Aresta<T> novaAresta;

        //obtem a origem da aresta a ser inserida
        verticeOrigem = obterVertice(origem);
        // se nulo é pq não tem origem ainda, ai adiciona
        if (verticeOrigem == null) {
            //cria vertice e salva na variavel
            verticeOrigem = adicionarVertice(origem);
        }
        //obtem o destino da aresta a ser inserida
        verticeDestino = obterVertice(destino);
        // se nulo é pq nao tem destino ainda, ai adiciona
        if (verticeDestino == null) {
            //cria vertice e salva na variavel
            verticeDestino = adicionarVertice(destino);
        }

        //cria nova aresta com os vertices novos  e peso
        // se o vertice ja existisse ia só adicionar aqui mesmo
        novaAresta = new Aresta<T>(verticeOrigem, verticeDestino, peso);
        // atualiza a lista de arestas
        this.arestas.add(novaAresta);
    }

    public void buscaEmLargura() {
        ArrayList<Vertice<T>> marcados = new ArrayList<Vertice<T>>();
        ArrayList<Vertice<T>> fila = new ArrayList<Vertice<T>>();
        // primeiro vertice do grafo
        Vertice<T> atual = this.vertices.get(0);
        fila.add(atual);
        // loop para iterar enquanto tiver vertices na fila
        while (fila.size() > 0) {
            atual = fila.get(0);  //pega o primeiro da fila
            fila.remove(0); //remove da fila
            marcados.add(atual);  //marca como visitado
            //print da busca
            System.out.println(atual.getValor());

            //lista de possiveis destinos -> função retorna as arestas que tem os possiveis destinos do vertice atual
            ArrayList<Aresta<T>> destinos = this.obterDestinos(atual);
            Vertice<T> proximo;

            //itera para cada possivel destino
            for (int i = 0; i < destinos.size(); i++) {
                //salva vertice de destino do destino atual
                proximo = destinos.get(i).getDestino();
                //se o vertice nao foi visitado e não esta na fila adiciona na fila
                if (!marcados.contains(proximo) && !fila.contains(proximo)) {
                    fila.add(proximo);
                }
            }
        }
    }

    private ArrayList<Aresta<T>> obterDestinos(Vertice<T> v) {
        //lista de destinos
        ArrayList<Aresta<T>> destinos = new ArrayList<Aresta<T>>();
        Aresta<T> atual;
        //itera baseado na quantidade de arestas do grafo
        for (int i = 0; i < this.arestas.size(); i++) {
            // define como atual a aresta da posicao [i]
            atual = this.arestas.get(i);
            // se o vertice origem da aresta atual for igual ao vertice recebido
            // então a aresta atual é um dos destinos possíveis do vertice recebido
            if (atual.getOrigem().equals(v))
                // add na lista de destinos
                destinos.add(atual);
        }
        return destinos;
    }

    public ArrayList<Aresta<T>> algoritmoPrim() {

        // Verifica se a lista de vertices esta vazia (return null se está)
        if (this.vertices.isEmpty()) return null;

        // Lista que armazena vertices já visitados
        ArrayList<Vertice<T>> visitados = new ArrayList<Vertice<T>>();

        // Lista que armazena a arvore geradora mínima, ou seja, a resposta do algoritmo
        ArrayList<Aresta<T>> arvoreGMin = new ArrayList<Aresta<T>>();

        // Lista que irá armazenar as arestas possiveis para a navegação da AGM
        ArrayList<Aresta<T>> arestasPossiveis = new ArrayList<>();

        // Veriavel que armazena o vértice atual, inicializada com o primeiro vértice da lista.
        Vertice<T> verticeAtual = this.vertices.getFirst();

        // Adiciona o vértice atual a lista dos vértices já visitados por este algoritmo.
        // Antes adicionava o .getValor do vertice
        visitados.add(verticeAtual);

        // Loop para rodar enquanto não visitarmos todos os vértices.
        while (visitados.size() < this.vertices.size()) {
            //obtem os possiveis destinos do vertice atual
            ArrayList<Aresta<T>> destinos = this.obterDestinos(verticeAtual);
            // Para cada aresta na lista de destinos
            for (Aresta<T> a : destinos) {
                // condição para garantir que o vertice não seja revisitado
                if (!visitados.contains(a.getDestino())) {
                    arestasPossiveis.add(a);
                }

                // Variável menorPeso
                float menorPeso = 9999.9f;
                // Variável menorAresta que conterá a aresta de menor peso (caminho, comprimento...)
                Aresta<T> menorAresta = null;
                // para cada aresta da lista de arestasPossiveis
                for (Aresta<T> aresta : arestasPossiveis) {
                    // verifica se o vertice de destino ainda não foi visitado e se o peso é menor que o atual menorpeso
                    if (!visitados.contains(aresta.getDestino()) && aresta.getPeso() < menorPeso) {
                        //se sim atualiza o menor peso e a menor aresta
                        menorPeso = aresta.getPeso();
                        menorAresta = aresta;
                    }
                }
                // sem aresta valida provavelmente é desconexo
                if (menorAresta == null){
                    return null;
                }
                // adiciona a aresta mínima na array da AGM
                arvoreGMin.add(menorAresta);
                // itera pro proximo vertice com base na menor aresta
                verticeAtual = menorAresta.getDestino();
                //atualiza visitados
                visitados.add(verticeAtual);
                //tira das destinos possíveis a menoraresta
                arestasPossiveis.remove(menorAresta);

            }
        }
        return arvoreGMin;
    }
}
