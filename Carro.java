public class Carro {
    String marca;
    String modelo;
    int ano;
    double preco;
    double quilometragem;

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quilometragem: " + quilometragem + " km");
        System.out.println("---------------------------");
    }

    void atualizarPreco(double novoPreco) {
        preco = novoPreco;
        System.out.println("Preço atualizado para R$ " + preco);
    }
}


