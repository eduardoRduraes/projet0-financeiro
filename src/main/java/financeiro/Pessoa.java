package financeiro;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "pessoa")
public class Pessoa implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pessoa_id")
    private Integer pessoaId;
    
    @Column(name = "nome_pessoa", nullable = false, length = 100)
    private String nomePessoa;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cargo_id")
    private Cargo cargo;
    
    // Construtores
    public Pessoa() {}
    
    public Pessoa(String nomePessoa, Cargo cargo) {
        this.nomePessoa = nomePessoa;
        this.cargo = cargo;
    }
    
    // Getters e Setters
    public Integer getPessoaId() {
        return pessoaId;
    }
    
    public void setPessoaId(Integer pessoaId) {
        this.pessoaId = pessoaId;
    }
    
    public String getNomePessoa() {
        return nomePessoa;
    }
    
    public void setNomePessoa(String nomePessoa) {
        this.nomePessoa = nomePessoa;
    }
    
    public Cargo getCargo() {
        return cargo;
    }
    
    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(pessoaId, pessoa.pessoaId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(pessoaId);
    }
    
    @Override
    public String toString() {
        return "Pessoa{" +
                "pessoaId=" + pessoaId +
                ", nomePessoa='" + nomePessoa + '\'' +
                ", cargo=" + (cargo != null ? cargo.getNomeCargo() : "null") +
                '}';
    }
}