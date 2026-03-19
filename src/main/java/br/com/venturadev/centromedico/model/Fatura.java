/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import br.com.venturadev.centromedico.enuns.StatusFatura;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "faturas")
public class Fatura implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_emissao", nullable = false, updatable = false)
    private LocalDateTime dataEmissao;

    @Column(name = "data_vencimento", nullable = false)
    private LocalDate dataVencimento;

    @Column(name = "valor_total", nullable = false)
    private float valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusFatura status;

    @OneToMany(mappedBy = "fatura", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemFatura> itens = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_consulta")
    private Consulta consulta;

    public Fatura() {
        this.dataEmissao = LocalDateTime.now();
        this.status = StatusFatura.ABERTA;
    }

    // --- Métodos de Negócio ---
    /**
     * Calcula os impostos (ex: ISS/PIS/COFINS) sobre o valor total.
     *
     * @param percentual Alíquota de imposto (ex: 5.0f para 5%).
     * @return O valor calculado do imposto.
     */
    public float calcularImpostos(float percentual) {
        return (this.valorTotal * percentual) / 100;
    }

    /**
     * Soma o valor de todos os itens e fecha a conta para pagamento.
     */
    public void fecharConta() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Não é possível fechar uma fatura sem itens.");
        }

        this.valorTotal = (float) itens.stream()
                .mapToDouble(ItemFatura::getPrecoUnitario)
                .sum();

        this.status = StatusFatura.ABERTA;

        // Define o vencimento baseado no prazo do convênio se houver
        if (consulta != null && consulta.getPaciente().getNome() != null) {
            int dias = consulta.getPaciente().getPlanoSaude().getConvenio().getPrazoPagamentoDias();
            this.dataVencimento = LocalDate.now().plusDays(dias);
        } else {
            this.dataVencimento = LocalDate.now().plusDays(1); // Particular/Imediato
        }
    }

    // --- Getters e Setters ---
    // (Omitidos para brevidade)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDateTime dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public StatusFatura getStatus() {
        return status;
    }

    public void setStatus(StatusFatura status) {
        this.status = status;
    }

    public List<ItemFatura> getItens() {
        return itens;
    }

    public void setItens(List<ItemFatura> itens) {
        this.itens = itens;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }
    
    
}
