package negociador;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SimulacaoRequest(
        @NotBlank String cliente,
        @NotNull @Positive BigDecimal valorOriginal,
        @NotNull LocalDate vencimento,
        @NotNull @Positive BigDecimal valorMensal) {
}