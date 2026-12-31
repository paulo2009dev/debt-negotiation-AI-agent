package negociador;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MensagemController {

    private final InterpretadorDeMensagem interpretador;

    public MensagemController(InterpretadorDeMensagem interpretador) {
        this.interpretador = interpretador;
    }

    @PostMapping("/mensagens")
    public MensagemInterpretada interpretar(@Valid @RequestBody MensagemRequest pedido) {
        return interpretador.interpretar(pedido.mensagem());
    }
}