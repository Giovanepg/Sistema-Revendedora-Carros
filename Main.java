public class Main {
     public static void main(String[] args) {

        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2022;
        carro1.preco = 120000;
        carro1.quilometragem = 15000;

        carro2.marca = "Ford";
        carro2.modelo = "Focus";
        carro2.ano = 2018;
        carro2.preco = 65000;
        carro2.quilometragem = 60000;

        carro1.exibirInformacoes();
        carro2.atualizarPreco(63000);
        carro2.exibirInformacoes();
    }
}

