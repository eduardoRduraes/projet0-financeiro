package financeiro;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "pessoa_salario_consolidado")
public class PessoaSalarioConsolidado implements Serializable {
    
    @Id
    @Column(name = "pessoa_id")
    private Integer pessoaId;
    
    @Column(name = "nome_pessoa", nullable = false, length = 100)
    private String nomePessoa;
    
    @Column(name = "nome_cargo", nullable = false, length = 100)
    private String nomeCargo;
    
    @Column(name = "salario", nullable = false, precision = 10, scale = 2)
    private BigDecimal salario;
    
    // Construtores
    public PessoaSalarioConsolidado() {}
    
    public PessoaSalarioConsolidado(Integer pessoaId, String nomePessoa, String nomeCargo, BigDecimal salario) {
        this.pessoaId = pessoaId;
        this.nomePessoa = nomePessoa;
        this.nomeCargo = nomeCargo;
        this.salario = salario;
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
    
    public String getNomeCargo() {
        return nomeCargo;
    }
    
    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }
    
    public BigDecimal getSalario() {
        return salario;
    }
    
    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PessoaSalarioConsolidado that = (PessoaSalarioConsolidado) o;
        return Objects.equals(pessoaId, that.pessoaId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(pessoaId);
    }
    
    @Override
    public String toString() {
        return "PessoaSalarioConsolidado{" +
                "pessoaId=" + pessoaId +
                ", nomePessoa='" + nomePessoa + '\'' +
                ", nomeCargo='" + nomeCargo + '\'' +
                ", salario=" + salario +
                '}';
    }
}