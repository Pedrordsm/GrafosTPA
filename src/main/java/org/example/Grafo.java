package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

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

    public String algoritmoPrim() {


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
                return resultadoFinalPrim(null);
            }

        }

        return resultadoFinalPrim(arvoreGMin);
    }



    private String rotaFinalDijkstra(float peso, ArrayList<Aresta<T>> caminho, int destino, int origem) {
        StringBuilder resultado = new StringBuilder();
        resultado.append("Rota ");
        int atual = destino;
        Stack<String> rota = new Stack<>();
        rota.add(caminho.get(atual).getDestino().getValor().toString());
        while (atual!= origem){
            rota.add(caminho.get(atual).getOrigem().getValor().toString());
            atual = this.vertices.indexOf(caminho.get(atual).getOrigem());
        }

        if (caminho.get(destino)!= null){
            while(!rota.empty()){
                resultado.append(rota.pop());
                if (rota.size()>0){
                    resultado.append(" -> ");
                }
            }
        }
        resultado.append(" Custo : ");
        resultado.append(peso);
        return resultado.toString();
    }

    public String algoritmoDijkstra(T origem , T destino){
        //Verifica se o destino nao é igual a origem
        if(origem.equals(destino)){ return origem.toString()+" -> "+ destino.toString() + " custo = 0"; }
        ArrayList<Boolean> visititados = new ArrayList<>();
        ArrayList<Aresta<T>> antecessor = new ArrayList<>();
        ArrayList<Float> peso = new ArrayList<>();
        float menorRotaEncontrada = Float.MAX_VALUE;

        //Controle de vetice sendo percorrido
        Vertice<T> vAtual = this.obterVertice(origem);
        int indicevAtual = this.vertices.indexOf(this.obterVertice(origem));
        int indicerVAnalizado ;
        int indicevDestino = this.vertices.indexOf(this.obterVertice(destino));
        //System.out.println(indicevDestino);
        int indicevOrigem = indicevAtual;

        if (vAtual == null){
            return "Origem desconhecida ou não encontrada.";
        }
        if (this.obterVertice(destino) == null){
            return "Destino desconhecido ou não encontrado.";
        }

        for(Vertice<T> vertice : this.vertices){

            //System.out.println(vertice.getValor());
            //iniciando os valores das listas com o indice da lista de vertices
            antecessor.add(null);
            peso.add(Float.MAX_VALUE);
            visititados.add(false);

        }
        peso.set(indicevAtual,(float) 0);
        while (true){
            // verificando caminhos apartir do nó com menor distancia da origem :)
            for (Aresta<T> a : this.arestas){
                // Apos encontrar uma aresta que saia do nó com menor distancia da origem
                if (a.getOrigem().getValor().equals(vAtual.getValor())){
                    //capturando indice do destino
                    indicerVAnalizado = this.vertices.indexOf(a.getDestino());
                    //varifica se a rota que ele possuí e menor que a nova rota
                    if (a.getPeso()+peso.get(indicevAtual) < peso.get(indicerVAnalizado) ){
                        //atualizando valores no indice do objeto que esta sendo analisado
                        peso.set(indicerVAnalizado, a.getPeso()+ peso.get(indicevAtual) );
                        antecessor.set(indicerVAnalizado, a);
                        //atualiza valor da menor rota encontrada
                        if ( a.getDestino().equals(this.vertices.get(indicevDestino)) && peso.get(indicerVAnalizado) < menorRotaEncontrada){
                            menorRotaEncontrada = peso.get(indicerVAnalizado);
                            System.out.println(menorRotaEncontrada);
                        }
                    }
                }
            }
            visititados.set(indicevAtual, true);
            //candidato a ser proximo escolhido para ser mapeado
            Vertice<T> sucessor = null;
            int indiceSucessor = 0;
            //Econtrando o novo nó com menor distancia da origem
            for (int i =0 ; i <= this.vertices.size()-1; i++){
                if (antecessor.get(i) != null && !visititados.get(i) ){
                    if (sucessor == null && !this.vertices.get(i).getValor().equals(this.vertices.get(indicevDestino).getValor()) ){
                        sucessor = this.vertices.get(i);

                        indiceSucessor = i;
                    }else if( peso.get(indiceSucessor)>peso.get(i) && peso.get(indiceSucessor)< menorRotaEncontrada && !sucessor.getValor().equals(this.vertices.get(indicevDestino))){
                        sucessor = this.vertices.get(i);

                        indiceSucessor = i;
                    }
                    if (peso.get(indiceSucessor) > menorRotaEncontrada){
                        sucessor = null;
                    }
                }
            }

            if (sucessor==null){
                break;
            }
            indicevAtual = indiceSucessor;
            vAtual = this.vertices.get(indicevAtual);
            System.out.println( vAtual.getValor());

        }


        return rotaFinalDijkstra(peso.get(indicevDestino), antecessor , indicevDestino, indicevOrigem );

    }
    private String resultadoFinalPrim(ArrayList<Aresta<T>> lista){
        StringBuilder resultado = new StringBuilder();
        if (lista == null){
            return "O Grafo em questão tem vertices desconexos.";
        }
        for (Aresta<T> aresta : lista){
            resultado.append(aresta.getOrigem().getValor().toString());
            resultado.append(" -> ");
            resultado.append(aresta.getDestino().getValor().toString());
        }
        return resultado.toString();
    }


}