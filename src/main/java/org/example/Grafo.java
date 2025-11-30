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
        //não achou
        return null;
    }

    public void adicionarAresta(T origem, T destino, float peso){
        Vertice<T> verticeOrigem, verticeDestino;
        Aresta<T> novaAresta;

        //obtem a origem da aresta a ser inserida
        verticeOrigem = obterVertice(origem);
        // se nulo é pq não tem origem ainda, ai adiciona
        if (verticeOrigem == null){
            //cria vertice e salva na variavel
            verticeOrigem = adicionarVertice(origem);
        }
        //obtem o destino da aresta a ser inserida
        verticeDestino = obterVertice(destino);
        // se nulo é pq nao tem destino ainda, ai adiciona
        if (verticeDestino == null){
            //cria vertice e salva na variavel
            verticeDestino = adicionarVertice(destino);
        }

        //cria nova aresta com os vertices novos  e peso
        // se o vertice ja existisse ia só adicionar aqui mesmo
        novaAresta = new Aresta<T>(verticeOrigem, verticeDestino, peso);
        // atualiza a lista de arestas
        this.arestas.add(novaAresta);
    }

    public void buscaEmLargura(){
        ArrayList<Vertice<T>> marcados = new ArrayList<Vertice<T>>();
        ArrayList<Vertice<T>> fila = new ArrayList<Vertice<T>>();
        // primeiro vertice do grafo
        Vertice<T> atual = this.vertices.get(0);
        fila.add(atual);
        // loop para iterar enquanto tiver vertices na fila
        while (fila.size() > 0){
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
    private ArrayList<Aresta<T>> obterDestinos(Vertice<T> v){
        //lista de destinos
        ArrayList<Aresta<T>> destinos = new ArrayList<Aresta<T>>();
        Aresta<T> atual;
        //itera baseado na quantidade de arestas do grafo
        for (int i = 0; i < this.arestas.size(); i++){
            // define como atual a aresta da posicao [i]
            atual = this.arestas.get(i);
            // se o vertice origem da aresta atual for igual ao vertice recebido
            // então a aresta atual é um dos destinos possíveis do vertice recebido
            if(atual.getOrigem().equals(v))
                // add na lista de destinos
                destinos.add(atual);
        }
        return destinos;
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