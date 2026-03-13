import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

// Classe principal do grafo - representa o mapa urbano
public class Grafo {

    // Lista de adjacências: cada local aponta para seus vizinhos e distâncias
    private Map<String, List<Aresta>> adjacencias = new HashMap<>();

    public Grafo() {
    }

    // Adiciona um local (vértice) ao mapa, se ainda não existir
    public void adicionarVertice(String local) {
        this.adjacencias.putIfAbsent(local, new ArrayList<>());
    }

    // Adiciona uma rota entre dois locais com distância em km (nos dois sentidos)
    public void adicionarAresta(String origem, String destino, double distancia) {
        this.adicionarVertice(origem);
        this.adicionarVertice(destino);
        this.adjacencias.get(origem).add(new Aresta(destino, distancia));
        this.adjacencias.get(destino).add(new Aresta(origem, distancia)); // bidirecional
    }

    // Algoritmo de Dijkstra - encontra o menor caminho entre origem e destino
    public ResultadoCaminho encontrarMenorCaminho(String origem, String destino) {

        // Verifica se os dois locais existem no mapa
        if (!this.adjacencias.containsKey(origem) || !this.adjacencias.containsKey(destino)) {
            return null;
        }

        HashMap<String, Double> distancias = new HashMap<>();       // distâncias mínimas conhecidas
        HashMap<String, String> predecessores = new HashMap<>();    // predecessores (para reconstruir o caminho)
        HashSet<String> visitados = new HashSet<>();                 // locais já visitados
        PriorityQueue<VerticeDistancia> fila = new PriorityQueue<>(); // fila de prioridade (menor distância primeiro)

        // Inicializa todas as distâncias como infinito
        for (String local : this.adjacencias.keySet()) {
            distancias.put(local, Double.POSITIVE_INFINITY);
        }

        // Distância da origem para ela mesma é 0
        distancias.put(origem, 0.0);
        fila.offer(new VerticeDistancia(origem, 0.0));

        // Processa enquanto houver locais na fila
        while (!fila.isEmpty()) {
            VerticeDistancia atual = fila.poll();
            String localAtual = atual.vertice;

            if (!visitados.contains(localAtual)) {
                visitados.add(localAtual);

                // Se chegou ao destino, encerra o loop
                if (localAtual.equals(destino)) {
                    break;
                }

                // Relaxamento: verifica se há caminho mais curto pelos vizinhos
                for (Aresta aresta : this.adjacencias.get(localAtual)) {
                    if (!visitados.contains(aresta.destino)) {
                        double novaDistancia = distancias.get(localAtual) + aresta.peso;

                        // Atualiza se encontrou distância menor
                        if (novaDistancia < distancias.get(aresta.destino)) {
                            distancias.put(aresta.destino, novaDistancia);
                            predecessores.put(aresta.destino, localAtual);
                            fila.offer(new VerticeDistancia(aresta.destino, novaDistancia));
                        }
                    }
                }
            }
        }

        // Retorna null se não existir caminho entre os locais
        if (!predecessores.containsKey(destino) && !origem.equals(destino)) {
            return null;
        }

        // Reconstrói o caminho percorrendo os predecessores de trás pra frente
        ArrayList<String> caminho = new ArrayList<>();
        String atual = destino;
        while (atual != null) {
            caminho.add(0, atual); // insere no início para manter a ordem correta
            atual = predecessores.get(atual);
        }

        return new ResultadoCaminho(caminho, distancias.get(destino));
    }

    // Retorna todos os locais cadastrados no mapa
    public Set<String> getVertices() {
        return this.adjacencias.keySet();
    }

    // Exibe todas as conexões do mapa no console
    public void exibirGrafo() {
        System.out.println("\n=== MAPA DE ROTAS URBANAS ===");

        for (String local : this.adjacencias.keySet()) {
            System.out.print(local + " -> ");

            // Lista os vizinhos e suas distâncias
            for (Aresta aresta : this.adjacencias.get(local)) {
                System.out.printf("%s (%.1fkm) ", aresta.destino, aresta.peso);
            }

            System.out.println();
        }

        System.out.println("============================\n");
    }

    // Representa uma conexão entre dois locais com peso (distância)
    private static class Aresta {
        String destino;
        double peso;

        public Aresta(String destino, double peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    // Usado na fila de prioridade - ordena pelo menor custo
    private static class VerticeDistancia implements Comparable<VerticeDistancia> {
        String vertice;
        double distancia;

        public VerticeDistancia(String vertice, double distancia) {
            this.vertice = vertice;
            this.distancia = distancia;
        }

        // Comparação para a fila de prioridade escolher sempre o menor caminho
        public int compareTo(VerticeDistancia outro) {
            return Double.compare(this.distancia, outro.distancia);
        }
    }

    // Armazena e exibe o resultado da busca de menor caminho
    public static class ResultadoCaminho {
        private List<String> caminho;
        private double distanciaTotal;

        public ResultadoCaminho(List<String> caminho, double distanciaTotal) {
            this.caminho = caminho;
            this.distanciaTotal = distanciaTotal;
        }

        public List<String> getCaminho() {
            return this.caminho;
        }

        public double getDistanciaTotal() {
            return this.distanciaTotal;
        }

        // Exibe a rota encontrada e a distância total no console
        public void exibir() {
            System.out.println("\n=== MENOR CAMINHO ENCONTRADO ===");
            System.out.println("Rota: " + String.join(" -> ", this.caminho));
            System.out.printf("Distância total: %.2f km\n", this.distanciaTotal);
            System.out.println("================================\n");
        }
    }
}
