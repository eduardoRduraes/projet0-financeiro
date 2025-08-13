package web;

import financeiro.*;
import util.RNException;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@ManagedBean(name = "financeiroBean")
@ViewScoped
public class FinanceiroBean implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private FinanceiroRN financeiroRN;
    private List<PessoaSalarioConsolidado> pessoasSalarioConsolidado;
    private List<Pessoa> pessoas;
    private List<Cargo> cargos;
    private List<Vencimentos> vencimentos;
    
    // Entidades para CRUD
    private Pessoa pessoaSelecionada;
    private Cargo cargoSelecionado;
    private Vencimentos vencimentoSelecionado;
    
    // Controle de processamento assíncrono
    private CompletableFuture<Void> calculoFuture;
    private boolean calculoEmAndamento;
    private String mensagemStatus;
    
    public FinanceiroBean() {
        this.financeiroRN = new FinanceiroRN();
        this.pessoasSalarioConsolidado = new ArrayList<>();
        this.pessoas = new ArrayList<>();
        this.cargos = new ArrayList<>();
        this.vencimentos = new ArrayList<>();
        this.pessoaSelecionada = new Pessoa();
        this.cargoSelecionado = new Cargo();
        this.vencimentoSelecionado = new Vencimentos();
        this.calculoEmAndamento = false;
        
        carregarDados();
    }
    
    // Método para carregar todos os dados
    public void carregarDados() {
        try {
            this.pessoasSalarioConsolidado = financeiroRN.listarPessoasSalarioConsolidado();
            this.pessoas = financeiroRN.listarTodasPessoas();
            this.cargos = financeiroRN.listarTodosCargos();
            this.vencimentos = financeiroRN.listarTodosVencimentos();
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    // Método para calcular salários de forma síncrona
    public void calcularSalarios() {
        try {
            financeiroRN.calcularSalarios();
            carregarDados(); // Recarrega os dados após o cálculo
            adicionarMensagemSucesso("Salários calculados com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao calcular salários: " + e.getMessage());
        }
    }
    
    // Método para calcular salários de forma assíncrona
    public void calcularSalariosAssincrono() {
        if (calculoEmAndamento) {
            adicionarMensagemAviso("Cálculo já está em andamento. Aguarde...");
            return;
        }
        
        calculoEmAndamento = true;
        mensagemStatus = "Iniciando cálculo dos salários...";
        
        calculoFuture = financeiroRN.calcularSalariosAssincrono()
            .thenRun(() -> {
                // Executa após o cálculo
                calculoEmAndamento = false;
                mensagemStatus = "Cálculo concluído com sucesso!";
                
                // Recarrega os dados na thread principal
                carregarDados();
                adicionarMensagemSucesso("Salários calculados com sucesso (processamento assíncrono)!");
            })
            .exceptionally(throwable -> {
                calculoEmAndamento = false;
                mensagemStatus = "Erro no cálculo: " + throwable.getMessage();
                
                adicionarMensagemErro("Erro ao calcular salários: " + throwable.getMessage());
                return null;
            });
        
        adicionarMensagemInfo("Cálculo iniciado em segundo plano. Aguarde...");
    }
    
    // Método para verificar status do cálculo assíncrono
    public void verificarStatusCalculo() {
        if (calculoFuture != null && calculoFuture.isDone() && calculoEmAndamento) {
            calculoEmAndamento = false;
            carregarDados();
        }
    }
    
    // CRUD Pessoa
    public void salvarPessoa() {
        try {
            financeiroRN.salvarPessoa(pessoaSelecionada);
            carregarDados();
            pessoaSelecionada = new Pessoa();
            adicionarMensagemSucesso("Pessoa salva com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao salvar pessoa: " + e.getMessage());
        }
    }
    
    public void editarPessoa(Pessoa pessoa) {
        this.pessoaSelecionada = pessoa;
    }
    
    public void excluirPessoa(Pessoa pessoa) {
        try {
            financeiroRN.excluirPessoa(pessoa);
            carregarDados();
            adicionarMensagemSucesso("Pessoa excluída com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao excluir pessoa: " + e.getMessage());
        }
    }
    
    public void novaPessoa() {
        this.pessoaSelecionada = new Pessoa();
    }
    
    // CRUD Cargo
    public void salvarCargo() {
        try {
            financeiroRN.salvarCargo(cargoSelecionado);
            carregarDados();
            cargoSelecionado = new Cargo();
            adicionarMensagemSucesso("Cargo salvo com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao salvar cargo: " + e.getMessage());
        }
    }
    
    public void editarCargo(Cargo cargo) {
        this.cargoSelecionado = cargo;
    }
    
    public void excluirCargo(Cargo cargo) {
        try {
            financeiroRN.excluirCargo(cargo);
            carregarDados();
            adicionarMensagemSucesso("Cargo excluído com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao excluir cargo: " + e.getMessage());
        }
    }
    
    public void novoCargo() {
        this.cargoSelecionado = new Cargo();
    }
    
    // CRUD Vencimentos
    public void salvarVencimento() {
        try {
            financeiroRN.salvarVencimento(vencimentoSelecionado);
            carregarDados();
            vencimentoSelecionado = new Vencimentos();
            adicionarMensagemSucesso("Vencimento salvo com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao salvar vencimento: " + e.getMessage());
        }
    }
    
    public void editarVencimento(Vencimentos vencimento) {
        this.vencimentoSelecionado = vencimento;
    }
    
    public void excluirVencimento(Vencimentos vencimento) {
        try {
            financeiroRN.excluirVencimento(vencimento);
            carregarDados();
            adicionarMensagemSucesso("Vencimento excluído com sucesso!");
        } catch (RNException e) {
            adicionarMensagemErro("Erro ao excluir vencimento: " + e.getMessage());
        }
    }
    
    public void novoVencimento() {
        this.vencimentoSelecionado = new Vencimentos();
    }
    
    // Métodos auxiliares para mensagens
    private void adicionarMensagemSucesso(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", mensagem));
    }
    
    private void adicionarMensagemErro(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", mensagem));
    }
    
    private void adicionarMensagemAviso(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_WARN, "Aviso", mensagem));
    }
    
    private void adicionarMensagemInfo(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Informação", mensagem));
    }
    
    // Getters e Setters
    public List<PessoaSalarioConsolidado> getPessoasSalarioConsolidado() {
        return pessoasSalarioConsolidado;
    }
    
    public void setPessoasSalarioConsolidado(List<PessoaSalarioConsolidado> pessoasSalarioConsolidado) {
        this.pessoasSalarioConsolidado = pessoasSalarioConsolidado;
    }
    
    public List<Pessoa> getPessoas() {
        return pessoas;
    }
    
    public void setPessoas(List<Pessoa> pessoas) {
        this.pessoas = pessoas;
    }
    
    public List<Cargo> getCargos() {
        return cargos;
    }
    
    public void setCargos(List<Cargo> cargos) {
        this.cargos = cargos;
    }
    
    public List<Vencimentos> getVencimentos() {
        return vencimentos;
    }
    
    public void setVencimentos(List<Vencimentos> vencimentos) {
        this.vencimentos = vencimentos;
    }
    
    public Pessoa getPessoaSelecionada() {
        return pessoaSelecionada;
    }
    
    public void setPessoaSelecionada(Pessoa pessoaSelecionada) {
        this.pessoaSelecionada = pessoaSelecionada;
    }
    
    public Cargo getCargoSelecionado() {
        return cargoSelecionado;
    }
    
    public void setCargoSelecionado(Cargo cargoSelecionado) {
        this.cargoSelecionado = cargoSelecionado;
    }
    
    public Vencimentos getVencimentoSelecionado() {
        return vencimentoSelecionado;
    }
    
    public void setVencimentoSelecionado(Vencimentos vencimentoSelecionado) {
        this.vencimentoSelecionado = vencimentoSelecionado;
    }
    
    public boolean isCalculoEmAndamento() {
        return calculoEmAndamento;
    }
    
    public String getMensagemStatus() {
        return mensagemStatus;
    }
    
    public Vencimentos.TipoVencimento[] getTiposVencimento() {
        return Vencimentos.TipoVencimento.values();
    }
}