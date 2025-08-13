package financeiro;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "cargo")
public class Cargo implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cargo_id")
    private Integer cargoId;
    
    @Column(name = "nome_cargo", nullable = false, length = 100)
    private String nomeCargo;
    
    @OneToMany(mappedBy = "cargo", fetch = FetchType.LAZY)
    private List<Pessoa> pessoas;
    
    @OneToMany(mappedBy = "cargo", fetch = FetchType.LAZY)
    private List<CargoVencimentos> cargoVencimentos;
    
    // Construtores
    public Cargo() {}
    
    public Cargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }
    
    // Getters e Setters
    public Integer getCargoId() {
        return cargoId;
    }
    
    public void setCargoId(Integer cargoId) {
        this.cargoId = cargoId;
    }
    
    public String getNomeCargo() {
        return nomeCargo;
    }
    
    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }
    
    public List<Pessoa> getPessoas() {
        return pessoas;
    }
    
    public void setPessoas(List<Pessoa> pessoas) {
        this.pessoas = pessoas;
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
        Cargo cargo = (Cargo) o;
        return Objects.equals(cargoId, cargo.cargoId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(cargoId);
    }
    
    @Override
    public String toString() {
        return "Cargo{" +
                "cargoId=" + cargoId +
                ", nomeCargo='" + nomeCargo + '\'' +
                '}';
    }
}