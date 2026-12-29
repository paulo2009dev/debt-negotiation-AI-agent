package negociador;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "dividas")
public class Divida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;
    private BigDecimal valorOriginal;
    private LocalDate vencimento;

    protected Divida() {
    }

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

    public Long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public BigDecimal getValorOriginal() {
        return valorOriginal;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }
}