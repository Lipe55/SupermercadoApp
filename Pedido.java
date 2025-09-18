import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Item> itens;
    private TipoPagamento pagamento;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        // Validação de estoque
        if (item.getQuantidade() <= item.getProduto().getQuantidadeEstoque()) {
            this.itens.add(item);
            // Atualiza o estoque
            int novoEstoque = item.getProduto().getQuantidadeEstoque() - item.getQuantidade();
            item.getProduto().setQuantidadeEstoque(novoEstoque);
            System.out.println("Item " + item.getProduto().getDescricao() + " adicionado.");
        } else {
            System.out.println("Erro: Estoque insuficiente para o produto " + item.getProduto().getDescricao());
            System.out.println("Estoque disponível: " + item.getProduto().getQuantidadeEstoque());
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Item item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public List<Item> getItens() {
        return itens;
    }

    public Cliente getCliente() {
        return cliente;
    }
    
    public TipoPagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(TipoPagamento pagamento) {
        this.pagamento = pagamento;
    }
}