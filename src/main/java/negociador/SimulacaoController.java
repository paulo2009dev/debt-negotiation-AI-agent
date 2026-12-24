package negociador;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
public class SimulacaoController {

    private final CalculadoraDeSaldo calculadora = new CalculadoraDeSaldo();
    private final SimuladorDeParcelas simulador = new SimuladorDeParcelas();

    @PostMapping("/simulacoes")
    public SimulacaoResponse simular(@Valid @RequestBody SimulacaoRequest pedido) {
        LocalDate hoje = LocalDate.now();

        Divida divida = new Divida(pedido.cliente(), pedido.valorOriginal(), pedido.vencimento());
        BigDecimal saldo = calculadora.calcularSaldo(divida, hoje);

        if (!simulador.propostaValida(saldo, pedido.valorMensal())) {
            return new SimulacaoResponse(pedido.cliente(), saldo, false, 0, BigDecimal.ZERO, BigDecimal.ZERO);
        }

        int quantidade = simulador.calcularQuantidade(saldo, pedido.valorMensal());

        return new SimulacaoResponse(
                pedido.cliente(),
                saldo,
                true,
                quantidade,
                simulador.calcularParcela(saldo, quantidade),
                simulador.calcularUltimaParcela(saldo, quantidade));
    }
}