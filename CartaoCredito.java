public class CartaoCredito {
    double limite;
    double fatura;
    String cliente;

    public void aumentaLimite(double valor) {
        limite += valor;
    }

    public void diminuiLimite(double valor) {
        limite -= valor;
    }

    public void realizaCompra(double valorCompra) {
        if (fatura + valorCompra <= limite) {
            fatura += valorCompra;
            System.out.println("Compra realizada!");
        } else {
            System.out.println("Limite insuficiente!");
        }
    }

    public void imprimeFatura() {
        System.out.println("Fatura atual: " + fatura);
    }
}