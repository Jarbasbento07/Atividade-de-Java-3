import java.time.Year;

public class Jogador {
    String nome;
    String posicao;
    int anoNascimento;
    String nacionalidade;
    double altura;
    double peso;

    public int calcularIdade() {
        int anoAtual = Year.now().getValue();
        return anoAtual - anoNascimento;
    }

    public int tempoAposentadoria() {
        int idade = calcularIdade();

        if (posicao.equalsIgnoreCase("defesa")) {
            return 40 - idade;
        } else if (posicao.equalsIgnoreCase("meio")) {
            return 38 - idade;
        } else {
            return 35 - idade;
        }
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Posição: " + posicao);
        System.out.println("Idade: " + calcularIdade());
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso);
        System.out.println("Falta para aposentar: " + tempoAposentadoria() + " anos");
    }
}