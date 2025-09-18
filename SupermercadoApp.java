import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SupermercadoApp {

    private static List<Produto> produtosDisponiveis = new ArrayList<>();
    private static Pedido pedidoAtual = null;

    public static void main(String[] args) {
        // Inicializa o estoque de produtos
        inicializarEstoque();

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        novoPedido(scanner);
                        break;
                    case 2:
                        realizarPagamento(scanner);
                        break;
                    case 0:
                        System.out.println("Saindo da aplicação. Obrigado!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, insira um número válido.");
            }
            System.out.println("-----------------------------------");
        }
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("===== MENU DO SUPERMERCADO =====");
        System.out.println("1) Novo pedido");
        System.out.println("2) Realizar pagamento");
        System.out.println("0) Sair da aplicação");
        System.out.print("Escolha uma opção: ");
    }

    public static void inicializarEstoque() {
        produtosDisponiveis.add(new Produto(Descricao.ARROZ, 7.50, 50));
        produtosDisponiveis.add(new Produto(Descricao.FEIJAO, 5.00, 40));
        produtosDisponiveis.add(new Produto(Descricao.FARINHA, 3.25, 30));
        produtosDisponiveis.add(new Produto(Descricao.LEITE, 4.00, 60));
    }

    public static void novoPedido(Scanner scanner) {
        System.out.println("\n--- NOVO PEDIDO ---");
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o CPF do cliente: ");
        String cpf = scanner.nextLine();

        Cliente cliente = new Cliente(nome, cpf);
        pedidoAtual = new Pedido(cliente);

        int continuar = 1;
        while (continuar == 1) {
            System.out.println("\nProdutos disponíveis:");
            for (int i = 0; i < produtosDisponiveis.size(); i++) {
                System.out.println((i + 1) + " - " + produtosDisponiveis.get(i));
            }

            System.out.print("Escolha o produto pelo número: ");
            int escolhaProduto = Integer.parseInt(scanner.nextLine());
            System.out.print("Digite a quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            if (escolhaProduto > 0 && escolhaProduto <= produtosDisponiveis.size()) {
                Produto produtoSelecionado = produtosDisponiveis.get(escolhaProduto - 1);
                Item novoItem = new Item(produtoSelecionado, quantidade);
                pedidoAtual.adicionarItem(novoItem);
            } else {
                System.out.println("Produto inválido.");
            }
            
            System.out.print("\nDeseja adicionar outro produto? (1 - Sim / 0 - Não): ");
            continuar = Integer.parseInt(scanner.nextLine());
        }
        System.out.println("Pedido criado com sucesso!");
    }

    public static void realizarPagamento(Scanner scanner) {
        if (pedidoAtual == null || pedidoAtual.getItens().isEmpty()) {
            System.out.println("\nNenhum pedido ativo para realizar o pagamento.");
            return;
        }

        System.out.println("\n--- REALIZAR PAGAMENTO ---");
        System.out.println("Cliente: " + pedidoAtual.getCliente().getNome());
        System.out.println("Itens do Pedido:");
        for(Item item : pedidoAtual.getItens()){
            System.out.println(" - " + item);
        }
        
        System.out.printf("TOTAL DO PEDIDO: R$%.2f\n", pedidoAtual.calcularTotal());

        System.out.println("\nFormas de pagamento:");
        for (int i = 0; i < TipoPagamento.values().length; i++) {
            System.out.println((i + 1) + " - " + TipoPagamento.values()[i]);
        }
        System.out.print("Escolha a forma de pagamento: ");
        int formaPagamento = Integer.parseInt(scanner.nextLine());
        
        if (formaPagamento > 0 && formaPagamento <= TipoPagamento.values().length) {
            TipoPagamento pagamentoSelecionado = TipoPagamento.values()[formaPagamento-1];
            pedidoAtual.setPagamento(pagamentoSelecionado);
            System.out.println("\nPagamento com " + pedidoAtual.getPagamento() + " realizado com sucesso!");
            System.out.println("Obrigado pela sua compra, " + pedidoAtual.getCliente().getNome() + "!");
            // Limpa o pedido atual para um novo cliente
            pedidoAtual = null; 
        } else {
            System.out.println("Forma de pagamento inválida.");
        }
    }
}