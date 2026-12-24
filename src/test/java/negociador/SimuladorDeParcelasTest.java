package negociador;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimuladorDeParcelasTest {

    private final SimuladorDeParcelas simulador = new SimuladorDeParcelas();

    @Test
    void deveCalcularQuantidadeDeParcelas() {
        int quantidade = simulador.calcularQuantidade(new BigDecimal("1077.00"), new BigDecimal("300.00"));

        assertEquals(4, quantidade);
    }

    @Test
    void deveAjustarCentavosNaUltimaParcela() {
        BigDecimal saldo = new BigDecimal("100.00");

        assertEquals(new BigDecimal("33.34"), simulador.calcularParcela(saldo, 3));
        assertEquals(new BigDecimal("33.32"), simulador.calcularUltimaParcela(saldo, 3));
    }

    @Test
    void deveAceitarExatamente92Parcelas() {
        assertTrue(simulador.propostaValida(new BigDecimal("9200.00"), new BigDecimal("100.00")));
    }

    @Test
    void deveRecusarMaisDe92Parcelas() {
        assertFalse(simulador.propostaValida(new BigDecimal("9300.00"), new BigDecimal("100.00")));
    }

    @Test
    void deveRecusarParcelaAbaixoDe20Reais() {
        assertFalse(simulador.propostaValida(new BigDecimal("1077.00"), new BigDecimal("20.00")));
    }

    @Test
    void deveRecusarValorMensalZero() {
        assertFalse(simulador.propostaValida(new BigDecimal("1077.00"), BigDecimal.ZERO));
    }
}