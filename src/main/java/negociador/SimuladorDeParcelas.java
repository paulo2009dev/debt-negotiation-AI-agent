package negociador;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SimuladorDeParcelas {

    private static final int MAXIMO_DE_PARCELAS = 92;
    private static final BigDecimal PARCELA_MINIMA = new BigDecimal("20.00");

    public boolean propostaValida(BigDecimal saldo, BigDecimal valorMensal) {
        if (valorMensal.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        int quantidade = calcularQuantidade(saldo, valorMensal);

        if (quantidade == 1) {
            return true;
        }

        if (quantidade > MAXIMO_DE_PARCELAS) {
            return false;
        }

        return calcularUltimaParcela(saldo, quantidade).compareTo(PARCELA_MINIMA) >= 0;
    }

    public int calcularQuantidade(BigDecimal saldo, BigDecimal valorMensal) {
        return saldo.divide(valorMensal, 0, RoundingMode.UP).intValue();
    }

    public BigDecimal calcularParcela(BigDecimal saldo, int quantidade) {
        return saldo.divide(BigDecimal.valueOf(quantidade), 2, RoundingMode.UP);
    }

    public BigDecimal calcularUltimaParcela(BigDecimal saldo, int quantidade) {
        BigDecimal parcela = calcularParcela(saldo, quantidade);
        BigDecimal totalDasAnteriores = parcela.multiply(BigDecimal.valueOf(quantidade - 1));

        return saldo.subtract(totalDasAnteriores);
    }
}
