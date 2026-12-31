package negociador;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class DividaController {

    private final DividaRepository repository;

    public DividaController(DividaRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/dividas")
    @ResponseStatus(HttpStatus.CREATED)
    public Divida cadastrar(@Valid @RequestBody DividaRequest pedido) {
        Divida divida = new Divida(pedido.cliente(), pedido.valorOriginal(), pedido.vencimento());

        return repository.save(divida);
    }

    @GetMapping("/dividas/{id}")
    public Divida buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dívida não encontrada"));
    }
}