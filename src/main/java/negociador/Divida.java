package negociador;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Divida {
    private final String cliente;
    private final BigDecimal valorOriginal;
    private final LocalDate vencimento;

    public Divida(String cliente, BigDecimal valorOriginal, LocalDate vencimento) {
        this.cliente = cliente;
        this.valorOriginal = valorOriginal;
        this.vencimento = vencimento;
    }

    public long diasDeAtraso(LocalDate hoje) {
        return ChronoUnit.DAYS.between(vencimento, hoje);
    }
    public long diasParaVencer(LocalDate hoje) {
        return ChronoUnit.DAYS.between(hoje, vencimento);
    }
    public boolean estaVencida(LocalDate hoje) {
        return hoje.isAfter(vencimento);
    }
    public String getCliente() {
        return cliente;
    }

    public BigDecimal getValorOriginal() {
        return valorOriginal;
    }

}


