public class Main {
    public static void main(String[] args) {

        Produto p1 = new Livro(001, "Memórias Póstumas de Brás Cubas", 80, 50, "Machado de Assis", 438);
        Produto p2 = new Livro(002, "A Hora da Estrela", 75, 100, "Clarice Lispector", 88);
        Produto p3 = new Eletronico(003, "Liquidificador", 120, 30, 3, "220");
        Produto p4 = new Eletronico(004, "Ar Condicionado", 250, 15, 8, "220");
        Produto p5 = new Eletronico(005, "Air Fryer", 100, 25, 6, "220");

        ItemVenda itemVenda1 = new ItemVenda(p1, 2);
        ItemVenda itemVenda2 = new ItemVenda(p4, 1);
        ItemVenda itemVenda3 = new ItemVenda(p3, 1);

        Venda venda1 = new Venda(1, "04/08/2025", "Pendente");
        venda1.addItem(itemVenda1);
        venda1.addItem(itemVenda2);

        System.out.println(venda1);


        Venda venda2 = new Venda(2, "03/08/2025", "Pendente");
        venda2.addItem(itemVenda3);
        venda2.addItem(itemVenda1);
        venda2.addItem(itemVenda2);

        venda2.removeItemVenda(itemVenda1);

        System.out.println(venda2);
    }

}