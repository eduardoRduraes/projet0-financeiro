package financeiro;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "cargo_vencimentos")
public class CargoVencimentos implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cargo_id", nullable = false)
    private Cargo cargo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vencimento_id", nullable = false)
    private Vencimentos vencimento;
    
    // Construtores
    public CargoVencimentos() {}
    
    public CargoVencimentos(Cargo cargo, Vencimentos vencimento) {
        this.cargo = cargo;
        this.vencimento = vencimento;
    }
    
    // Getters e Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Cargo getCargo() {
        return cargo;
    }
    
    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }
    
    public Vencimentos getVencimento() {
        return vencimento;
    }
    
    public void setVencimento(Vencimentos vencimento) {
        this.vencimento = vencimento;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargoVencimentos that = (CargoVencimentos) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "CargoVencimentos{" +
                "id=" + id +
                ", cargo=" + (cargo != null ? cargo.getNomeCargo() : "null") +
                ", vencimento=" + (vencimento != null ? vencimento.getDescricao() : "null") +
                '}';
    }
}