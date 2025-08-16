import java.util.ArrayList;

public class Venda {

    private int idVenda;
    private String data;
    private ArrayList<ItemVenda> listaItens;
    private String status;

    public Venda(int idVenda, String data, String status) {
        this.idVenda = idVenda;
        this.listaItens = new ArrayList<>();
        this.data = data;
        this.status = status;
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public ArrayList<ItemVenda> getListaItens() {
        return listaItens;
    }

    public void setListaItens(ArrayList<ItemVenda> listaItens) {
        this.listaItens = listaItens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addItem(ItemVenda item) {
        // Tentar atualizar estoque do produto associado ao ItemVenda
        boolean atualizado = item.getProduto().atualizarEstoque(item.getQuant());
        if (atualizado) {
            listaItens.add(item);
        } else {
            System.out.println("[ERRO] Estoque insuficiente para o produto: " + item.getProduto().getNome());
        }
    }

    public void removeItemVenda(ItemVenda item) {
        this.listaItens.remove(item);
    }

    public double calcularTotalVenda() {
        double total = 0.0;
        for (ItemVenda item : listaItens) {
            total += item.getProduto().getPrecoUnitario();
        }
        return total;
    }

    public double calcularTotalVendaComDesc() {
        double total = 0.0;
        for (ItemVenda item : listaItens) {
            total += item.getProduto().precoComDesconto();
        }
        return total;
    }

    @Override
    public String toString() {
        return "\n-----------------" +
                "\nVenda:" +
                "\nID: " + idVenda +
                "\nData da Venda: " + data +
                "\nLista de Itens: " + listaItens +
                "\nStatus: " + status +
                "\nValor Total: R$" +calcularTotalVenda() +
                "\nValor Total com Desconto: R$" +calcularTotalVendaComDesc() +
                "\n-----------------";
    }
}
