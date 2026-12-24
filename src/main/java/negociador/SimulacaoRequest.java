package negociador;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SimulacaoRequest(
        String cliente,
        BigDecimal valorOriginal,
        LocalDate vencimento,
        BigDecimal valorMensal) {
}