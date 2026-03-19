/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.venturadev.centromedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos_exames")
@PrimaryKeyJoinColumn(name = "id_registro")
public class PedidoExame extends RegistroClinico implements Serializable {

    @NotBlank(message = "A justificativa clínica é obrigatória para autorização do exame.")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String justificativa;

    @Column(nullable = false)
    private Boolean urgente = false;

    // Relacionamento com os tipos de exames solicitados (ex: Hemograma, Ressonância)
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "pedido_tipos_exames",
            joinColumns = @JoinColumn(name = "id_pedido"),
            inverseJoinColumns = @JoinColumn(name = "id_tipo_exame")
    )
    private List<TipoExame> examesSolicitados = new ArrayList<>();

    public PedidoExame() {
        super();
    }

    // --- Métodos de Negócio ---
    /**
     * Define o nível de prioridade para o sistema de agendamento de exames.
     * @return 
     */
    public String getNivelAtividade() {
        return Boolean.TRUE.equals(urgente) ? "HISTORICO (HIST)" : "NORMAL (ELETIVO)";
    }
    
    // Método para facilitar a adição
    public void adicionarExame(TipoExame exame) {
        this.examesSolicitados.add(exame);
    }
    
    public void gerarItensFatura(PedidoExame pedido, Fatura fatura) {
    for (TipoExame tipo : pedido.getExamesSolicitados()) {
        ItemFatura item = new ItemFatura();
        item.setDescricao("Exame: " + tipo.getNome());
        item.setValorUnitario(0);
        item.setQuantidade(1);
        item.setFatura(fatura);
        fatura.getItens().add(item);
    }
    
    }

    // --- Getters e Setters ---
    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public Boolean getUrgente() {
        return urgente;
    }

    public void setUrgente(Boolean urgente) {
        this.urgente = urgente;
    }

    public List<TipoExame> getExamesSolicitados() {
        return examesSolicitados;
    }

    public void setExamesSolicitados(List<TipoExame> examesSolicitados) {
        this.examesSolicitados = examesSolicitados;
    }
}
