package negociador;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class CalculadoraDeSaldo {

    private static final BigDecimal TAXA_MULTA = new BigDecimal("0.02");
    private static final BigDecimal TAXA_JUROS_MES = new BigDecimal("0.01");
    private static final BigDecimal DIAS_DO_MES = new BigDecimal("30");

    public BigDecimal calcularMulta(Divida divida, LocalDate hoje) {
        if (!divida.estaVencida(hoje)) {
            return BigDecimal.ZERO;
        }
        return divida.getValorOriginal()
                .multiply(TAXA_MULTA)
                .setScale(2, RoundingMode.HALF_UP);
    }


    public BigDecimal calcularJuros(Divida divida, LocalDate hoje) {
        if (!divida.estaVencida(hoje)) {
            return BigDecimal.ZERO;
        }

        BigDecimal dias = BigDecimal.valueOf(divida.diasDeAtraso(hoje));

        return divida.getValorOriginal()
                .multiply(TAXA_JUROS_MES)
                .multiply(dias)
                .divide(DIAS_DO_MES, 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularSaldo(Divida divida, LocalDate hoje) {
        return divida.getValorOriginal()
                .add(calcularMulta(divida, hoje))
                .add(calcularJuros(divida, hoje));
    }

}
