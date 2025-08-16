public class Produto {

    private int idProduto;
    private String nome;
    private float precoUnitario;
    private int quantEstoque;

    public Produto(int idProduto, String nome, float precoUnitario, int quantEstoque) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.quantEstoque = quantEstoque;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(float precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public int getQuantEstoque() {
        return quantEstoque;
    }

    public void setQuantEstoque(int quantEstoque) {
        this.quantEstoque = quantEstoque;
    }

    public float calcularValorEstoque() {
        return precoUnitario * quantEstoque;
    }

    public boolean atualizarEstoque(int quantidade){
        if (this.quantEstoque < quantidade) {
            return false;
        }else {
            setQuantEstoque( getQuantEstoque() - quantidade);
            return true;
        }
    }

    public float precoComDesconto() {
        return (float) (precoUnitario * 0.95);
    }

    @Override
    public String toString() {
        return "\n-----------------" + "Produto: " + "\n ID: " + idProduto + " \nNome: " + nome + "\nPreço unidade: R$" + precoUnitario + "\nQuantidade: " + quantEstoque + "\n-----------------";
    }
}
