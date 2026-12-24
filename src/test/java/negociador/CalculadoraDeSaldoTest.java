package negociador;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraDeSaldoTest {

    private final LocalDate hoje = LocalDate.of(2026, 12, 23);
    private final CalculadoraDeSaldo calculadora = new CalculadoraDeSaldo();

    @Test
    void deveSomarMultaEJurosQuandoVencida() {
        Divida divida = new Divida("Ana", new BigDecimal("1000.00"), LocalDate.of(2026, 7, 5));

        BigDecimal saldo = calculadora.calcularSaldo(divida, hoje);

        assertEquals(new BigDecimal("1077.00"), saldo);
    }

    @Test
    void naoDeveCobrarNadaAMaisQuandoVenceHoje() {
        Divida divida = new Divida("Ana", new BigDecimal("1000.00"), hoje);

        BigDecimal saldo = calculadora.calcularSaldo(divida, hoje);

        assertEquals(new BigDecimal("1000.00"), saldo);
    }

    @Test
    void naoDeveCobrarNadaAMaisQuandoAindaNaoVenceu() {
        Divida divida = new Divida("Ana", new BigDecimal("1000.00"), LocalDate.of(2027, 1, 21));

        BigDecimal saldo = calculadora.calcularSaldo(divida, hoje);

        assertEquals(new BigDecimal("1000.00"), saldo);
    }
}
