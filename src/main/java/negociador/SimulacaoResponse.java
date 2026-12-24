package negociador;

import java.math.BigDecimal;

public record SimulacaoResponse(
        String cliente,
        BigDecimal saldo,
        boolean aprovada,
        int quantidadeDeParcelas,
        BigDecimal valorDaParcela,
        BigDecimal valorDaUltimaParcela) {
}