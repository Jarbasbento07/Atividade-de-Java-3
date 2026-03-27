public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.cor = "Preto";
        carro.valor = 50000;

        System.out.println("Antes:");
        System.out.println("Cor: " + carro.cor);
        System.out.println("Valor: " + carro.valor);

        carro.darDesconto(5000);
        carro.pintar("Vermelho");

        System.out.println("Depois:");
        System.out.println("Cor: " + carro.cor);
        System.out.println("Valor: " + carro.valor);

        CartaoCredito cartao = new CartaoCredito();
        cartao.cliente = "João";
        cartao.limite = 2000;

        cartao.realizaCompra(500);
        cartao.realizaCompra(1800);
        cartao.imprimeFatura();

        Elevador elevador = new Elevador();
        elevador.inicializa(5, 10);

        elevador.entra();
        elevador.entra();
        elevador.sobe();

        System.out.println("Andar: " + elevador.getAndarAtual());
        System.out.println("Pessoas: " + elevador.getPessoas());

        Jogador jogador = new Jogador();
        jogador.nome = "Neymar";
        jogador.posicao = "atacante";
        jogador.anoNascimento = 1992;
        jogador.nacionalidade = "Brasileiro";
        jogador.altura = 1.75;
        jogador.peso = 68;

        jogador.mostrarDados();
    }
}