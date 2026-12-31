package negociador;

import java.math.BigDecimal;

public record MensagemInterpretada(
        Intencao intencao,
        BigDecimal valorMensal) {
}