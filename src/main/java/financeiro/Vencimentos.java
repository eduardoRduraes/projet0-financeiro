package financeiro;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "vencimentos")
public class Vencimentos implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vencimento_id")
    private Integer vencimentoId;
    
    @Column(name = "descricao", nullable = false, length = 100)
    private String descricao;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoVencimento tipo;
    
    @Column(name = "valor", nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;
    
    @OneToMany(mappedBy = "vencimento", fetch = FetchType.LAZY)
    private List<CargoVencimentos> cargoVencimentos;
    
    // Enum para tipo de vencimento
    public enum TipoVencimento {
        CREDITO, DEBITO
    }
    
    // Construtores
    public Vencimentos() {}
    
    public Vencimentos(String descricao, TipoVencimento tipo, BigDecimal valor) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.valor = valor;
    }
    
    // Getters e Setters
    public Integer getVencimentoId() {
        return vencimentoId;
    }
    
    public void setVencimentoId(Integer vencimentoId) {
        this.vencimentoId = vencimentoId;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public TipoVencimento getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoVencimento tipo) {
        this.tipo = tipo;
    }
    
    public BigDecimal getValor() {
        return valor;
    }
    
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    
    public List<CargoVencimentos> getCargoVencimentos() {
        return cargoVencimentos;
    }
    
    public void setCargoVencimentos(List<CargoVencimentos> cargoVencimentos) {
        this.cargoVencimentos = cargoVencimentos;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vencimentos that = (Vencimentos) o;
        return Objects.equals(vencimentoId, that.vencimentoId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(vencimentoId);
    }
    
    @Override
    public String toString() {
        return "Vencimentos{" +
                "vencimentoId=" + vencimentoId +
                ", descricao='" + descricao + '\'' +
                ", tipo=" + tipo +
                ", valor=" + valor +
                '}';
    }
}