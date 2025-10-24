import java.util.HashMap;
import java.util.Map;

public class EstoqueProdutos {

    private final Map<Long, Produto> estoqueProdutosMap;

    public EstoqueProdutos() {
        this.estoqueProdutosMap = new HashMap<>();
    }

    public void adicionarProduto(long cod, String nome, int quantidade, double preco) {
        estoqueProdutosMap.put(cod, new Produto(nome, quantidade, preco));
    }

    public void exibirProdutos() {
        System.out.println(estoqueProdutosMap);
    }

    public double calcularValorTotalEstoque() {
        if(estoqueProdutosMap.isEmpty())
            return 0;

        /*
        final double[] valorTotalEstoque = {0d};
         estoqueProdutosMap.values().forEach((p) -> valorTotalEstoque[0] += p.getPreco() * p.getQuantidade());
         return valorTotalEstoque[0];
        */

        return estoqueProdutosMap.values().stream().mapToDouble(p -> p.getPreco() * p.getQuantidade()).sum();
    }

    public Produto obterProdutoMaisCaro(){
        if(estoqueProdutosMap.isEmpty())
            return null;

        Produto produtoMaisCaro = null;
        double maiorPreco = Double.MIN_VALUE;

        for (Produto p : estoqueProdutosMap.values()){
            if(p.getPreco() > maiorPreco){
                produtoMaisCaro = p;
                maiorPreco = p.getPreco();
            }
        }

        return produtoMaisCaro;
    }

    public Produto obterProdutoMaisBarato(){
        if(estoqueProdutosMap.isEmpty())
            return null;

        Produto produtoMaisBarato = null;
        double menorPreco = Double.MAX_VALUE;

        for (Produto p : estoqueProdutosMap.values()){
            if(p.getPreco() < menorPreco){
                produtoMaisBarato = p;
                menorPreco = p.getPreco();
            }
        }

        return produtoMaisBarato;
    }

    public Produto obterProdutoMaiorQuantidadeValorTotalNoEstoque(){
        if(estoqueProdutosMap.isEmpty())
            return null;

        Produto produtoMaisCaro = null;
        double maiorPreco = Double.MIN_VALUE;

        for (Produto p : estoqueProdutosMap.values()){
            double precoXQuant = p.getPreco() * p.getQuantidade();
            if((precoXQuant) > maiorPreco){
                produtoMaisCaro = p;
                maiorPreco = precoXQuant;
            }
        }

        return produtoMaisCaro;
    }
}
