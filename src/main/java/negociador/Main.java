package negociador;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        LocalDate hoje = LocalDate.of(2026, 12, 23);

        Divida divida = new Divida("Ana", new BigDecimal("1000.00"), LocalDate.of(2026, 7, 5));

        System.out.println("Cliente: " + divida.getCliente());
        System.out.println("Valor original: R$ " + divida.getValorOriginal());
        if (divida.estaVencida(hoje)) {
            System.out.println("Dias de atraso: " + divida.diasDeAtraso(hoje));
        } else if (divida.diasParaVencer(hoje) == 0) {
            System.out.println("A dívida vence hoje.");
        } else if (divida.diasParaVencer(hoje) == 1) {
            System.out.println("Falta 1 dia para o vencimento da dívida.");
        } else {
            System.out.println("Faltam " + divida.diasParaVencer(hoje) + " dias para o vencimento da dívida.");
        }

        CalculadoraDeSaldo calculadora = new CalculadoraDeSaldo();

        System.out.println("Multa: R$ " + calculadora.calcularMulta(divida, hoje));
        System.out.println("Juros: R$ " + calculadora.calcularJuros(divida, hoje));
        System.out.println("Saldo: R$ " + calculadora.calcularSaldo(divida, hoje));

        BigDecimal saldo = calculadora.calcularSaldo(divida, hoje);
        BigDecimal valorMensal = new BigDecimal("300.00");

        SimuladorDeParcelas simulador = new SimuladorDeParcelas();
        if (simulador.propostaValida(saldo, valorMensal)) {
            int quantidade = simulador.calcularQuantidade(saldo, valorMensal);

            System.out.println("Quantidade de parcelas: " + quantidade);
            System.out.println("Valor da parcela: R$ " + simulador.calcularParcela(saldo, quantidade));
            System.out.println("Última parcela: R$ " + simulador.calcularUltimaParcela(saldo, quantidade));
        } else {
            System.out.println("Não foi possível parcelar com esse valor. Encaminhando para um atendente.");
        }
    }
}