public class Main {
    public static void main(String[] args) {
        EstoqueProdutos estoqueProdutos = new EstoqueProdutos();
        estoqueProdutos.exibirProdutos();

        estoqueProdutos.adicionarProduto(1L, "Produto A", 25, 5);
        estoqueProdutos.adicionarProduto(2L, "Produto B", 5, 20);
        estoqueProdutos.adicionarProduto(3L, "Produto C", 2, 15);

        estoqueProdutos.exibirProdutos();

        System.out.println("Valor total do Estoque: R$"+estoqueProdutos.calcularValorTotalEstoque());
        System.out.println("Produto Mais Caro: R$"+estoqueProdutos.obterProdutoMaisCaro());
        System.out.println("Produto Mais Barato: R$"+estoqueProdutos.obterProdutoMaisBarato());
        System.out.println("Produto Mais Caro no total: R$"+estoqueProdutos.obterProdutoMaiorQuantidadeValorTotalNoEstoque());
    }
}
