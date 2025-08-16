public class Livro extends Produto {

    private String autor;
    private int numeroPaginas;

    public Livro(int idProduto, String nome, float precoUnitario, int quantEstoque, String autor, int numeroPaginas) {
        super(idProduto, nome, precoUnitario, quantEstoque);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public float precoComDesconto() {
        return (float) (this.getPrecoUnitario() * 0.85);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "autor='" + autor + '\'' +
                ", numeroPaginas=" + numeroPaginas +
                '}';
    }
}
