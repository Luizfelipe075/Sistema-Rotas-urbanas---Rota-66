import java.util.*;

// Classe principal do sistema - cuida da interface e interação com o usuário
public class RotasUrbanas {

    private Grafo grafo;     // o mapa da cidade
    private Scanner scanner; // lê as entradas do usuário

    public RotasUrbanas() {
        this.grafo = new Grafo();
        this.scanner = new Scanner(System.in);
        inicializarMapa(); // monta o mapa ao iniciar o sistema
    }

    // Cadastra todos os locais e rotas da cidade no grafo
    private void inicializarMapa() {

        // Região Central
        grafo.adicionarAresta("Centro", "Shopping", 2.5);
        grafo.adicionarAresta("Centro", "Universidade", 3.2);
        grafo.adicionarAresta("Centro", "Hospital", 1.8);
        grafo.adicionarAresta("Centro", "Prefeitura", 1.2);

        // Região Norte
        grafo.adicionarAresta("Shopping", "Aeroporto", 8.5);
        grafo.adicionarAresta("Shopping", "Parque", 2.0);
        grafo.adicionarAresta("Universidade", "Aeroporto", 7.0);
        grafo.adicionarAresta("Universidade", "Biblioteca", 1.5);

        // Região Sul
        grafo.adicionarAresta("Hospital", "Estacao_Rodoviaria", 3.5);
        grafo.adicionarAresta("Hospital", "Teatro", 2.2);
        grafo.adicionarAresta("Prefeitura", "Teatro", 2.8);

        // Região Leste
        grafo.adicionarAresta("Parque", "Estadio", 4.0);
        grafo.adicionarAresta("Biblioteca", "Estadio", 3.5);
        grafo.adicionarAresta("Estadio", "Zoologico", 5.5);

        // Região Oeste
        grafo.adicionarAresta("Estacao_Rodoviaria", "Praia", 15.0);
        grafo.adicionarAresta("Teatro", "Museu", 1.8);
        grafo.adicionarAresta("Museu", "Praia", 12.0);

        // Conexões entre regiões
        grafo.adicionarAresta("Parque", "Biblioteca", 2.5);
        grafo.adicionarAresta("Zoologico", "Praia", 8.0);
        grafo.adicionarAresta("Aeroporto", "Estacao_Rodoviaria", 11.0);
    }

    // Exibe as opções disponíveis para o usuário
    private void exibirMenu() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE ROTAS URBANAS     ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("│ 1. Buscar menor rota entre dois locais    │");
        System.out.println("│ 2. Visualizar mapa completo                │");
        System.out.println("│ 3. Listar todos os locais disponíveis     │");
        System.out.println("│ 4. Sobre o sistema                         │");
        System.out.println("│ 0. Sair                                    │");
        System.out.println("└────────────────────────────────────────────┘");
        System.out.print("Escolha uma opção: ");
    }

    // Pede origem e destino ao usuário e exibe o menor caminho usando Dijkstra
    private void buscarMenorRota() {
        System.out.println("\n=== BUSCA DE MENOR ROTA ===");

        // Ordena os locais em ordem alfabética para exibição
        List<String> locais = new ArrayList<>(grafo.getVertices());
        Collections.sort(locais);

        System.out.println("\nLocais disponíveis:");
        for (int i = 0; i < locais.size(); i++) {
            System.out.printf("%2d. %s\n", (i + 1), locais.get(i).replace("_", " "));
        }

        // Lê os índices escolhidos pelo usuário
        System.out.print("\nDigite o número do local de origem: ");
        int indiceOrigem = scanner.nextInt() - 1;

        System.out.print("Digite o número do local de destino: ");
        int indiceDestino = scanner.nextInt() - 1;

        scanner.nextLine();

        // Valida se os índices estão dentro do intervalo válido
        if (indiceOrigem < 0 || indiceOrigem >= locais.size() ||
                indiceDestino < 0 || indiceDestino >= locais.size()) {
            System.out.println("\n❌ Locais inválidos!");
            return;
        }

        String origem = locais.get(indiceOrigem);
        String destino = locais.get(indiceDestino);

        System.out.println("\n🔍 Calculando menor rota...");

        // Chama o Dijkstra na classe Grafo
        Grafo.ResultadoCaminho resultado = grafo.encontrarMenorCaminho(origem, destino);

        if (resultado != null) {
            resultado.exibir();

            List<String> caminho = resultado.getCaminho();
            System.out.println("📍 Pontos de parada: " + (caminho.size() - 1));

            // Sugere o meio de transporte com base na distância
            if (resultado.getDistanciaTotal() < 5.0) {
                System.out.println(" Rota curta - Pode ir a pé!");
            } else if (resultado.getDistanciaTotal() < 10.0) {
                System.out.println(" Rota média - Recomendado usar veículo");
            } else {
                System.out.println(" Rota longa - Use transporte motorizado");
            }
        } else {
            System.out.println("\n Não foi possível encontrar uma rota entre esses locais!");
        }
    }

    // Exibe todos os locais cadastrados em formato de tabela
    private void listarLocais() {
        System.out.println("\n=== LOCAIS DISPONÍVEIS NO SISTEMA ===");

        List<String> locais = new ArrayList<>(grafo.getVertices());
        Collections.sort(locais);

        System.out.println("\nTotal de locais cadastrados: " + locais.size());
        System.out.println("\n┌────┬──────────────────────────────┐");
        System.out.println("│ Nº │ Local                        │");
        System.out.println("├────┼──────────────────────────────┤");

        for (int i = 0; i < locais.size(); i++) {
            System.out.printf("│ %2d │ %-28s │\n", (i + 1),
                    locais.get(i).replace("_", " "));
        }

        System.out.println("└────┴──────────────────────────────┘");
    }

    // Exibe informações gerais sobre o projeto
    private void exibirSobre() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           SOBRE O SISTEMA DE ROTAS URBANAS            ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\n PROJETO ACADÊMICO - ÁRVORES E GRAFOS");
        System.out.println(" Curso: Engenharia de Software");
        System.out.println(" Instituição: UniEVANGÉLICA");
        System.out.println(" Professor: Prof. Renato Luan");
        System.out.println("\n DESCRIÇÃO:");
        System.out.println("   Sistema de simulação de rotas urbanas utilizando");
        System.out.println("   estruturas de dados do tipo GRAFO.");
        System.out.println("\n TECNOLOGIAS:");
        System.out.println("   - Linguagem: Java");
        System.out.println("   - Estrutura: Grafo ponderado");
        System.out.println("   - Algoritmo: Dijkstra (menor caminho)");
        System.out.println("\n FUNCIONALIDADES:");
        System.out.println("   ✓ Representação de mapa urbano como grafo");
        System.out.println("   ✓ Busca de menor caminho entre locais");
        System.out.println("   ✓ Cálculo de distâncias otimizadas");
        System.out.println("   ✓ Visualização completa do mapa");
        System.out.println("\n CONCEITOS APLICADOS:");
        System.out.println("   • Grafos ponderados");
        System.out.println("   • Lista de adjacências");
        System.out.println("   • Algoritmo de Dijkstra");
        System.out.println("   • Fila de prioridade");
        System.out.println("   • Busca de caminhos mínimos");
        System.out.println("\n════════════════════════════════════════════════════════");
    }

    // Loop principal do sistema - fica rodando até o usuário escolher sair
    public void iniciar() {
        boolean continuar = true;

        System.out.println("\n Bem-vindo ao Sistema de Rotas Urbanas! ");

        while (continuar) {
            exibirMenu();

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine();

                // Direciona para a funcionalidade escolhida
                switch (opcao) {
                    case 1:
                        buscarMenorRota();
                        break;
                    case 2:
                        grafo.exibirGrafo();
                        break;
                    case 3:
                        listarLocais();
                        break;
                    case 4:
                        exibirSobre();
                        break;
                    case 0:
                        System.out.println("\n Obrigado! Até logo!");
                        continuar = false;
                        break;
                    default:
                        System.out.println("\n Opção inválida! Tente novamente.");
                }

                // Pausa entre ações para o usuário ler o resultado
                if (continuar && opcao != 0) {
                    System.out.print("\nPressione ENTER para continuar...");
                    scanner.nextLine();
                }

            } catch (InputMismatchException e) {
                // Captura erro se o usuário digitar algo que não seja número
                System.out.println("\n Entrada inválida! Digite um número.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    // Ponto de entrada do programa
    public static void main(String[] args) {
        RotasUrbanas sistema = new RotasUrbanas();
        sistema.iniciar();
    }
}
