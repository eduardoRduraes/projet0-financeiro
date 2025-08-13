package financeiro;

import util.DAOFactory;
import util.RNException;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FinanceiroRN {
    
    private FinanceiroDAO financeiroDAO;
    private static final ExecutorService executorService = Executors.newFixedThreadPool(5);
    
    public FinanceiroRN() {
        this.financeiroDAO = DAOFactory.criarFinanceiroDAO();
    }
    
    // Métodos para Pessoa
    public void salvarPessoa(Pessoa pessoa) throws RNException {
        if (pessoa == null) {
            throw new RNException("Pessoa não pode ser nula");
        }
        if (pessoa.getNomePessoa() == null || pessoa.getNomePessoa().trim().isEmpty()) {
            throw new RNException("Nome da pessoa é obrigatório");
        }
        if (pessoa.getCargo() == null) {
            throw new RNException("Cargo da pessoa é obrigatório");
        }
        
        try {
            if (pessoa.getPessoaId() == null) {
                financeiroDAO.salvarPessoa(pessoa);
            } else {
                financeiroDAO.atualizarPessoa(pessoa);
            }
        } catch (Exception e) {
            throw new RNException("Erro ao salvar pessoa: " + e.getMessage(), e);
        }
    }
    
    public void excluirPessoa(Pessoa pessoa) throws RNException {
        if (pessoa == null || pessoa.getPessoaId() == null) {
            throw new RNException("Pessoa inválida para exclusão");
        }
        
        try {
            // Remove da tabela consolidada primeiro
            financeiroDAO.excluirPessoaSalarioConsolidado(pessoa.getPessoaId());
            // Remove a pessoa
            financeiroDAO.excluirPessoa(pessoa);
        } catch (Exception e) {
            throw new RNException("Erro ao excluir pessoa: " + e.getMessage(), e);
        }
    }
    
    public Pessoa buscarPessoaPorId(Integer id) throws RNException {
        if (id == null) {
            throw new RNException("ID da pessoa não pode ser nulo");
        }
        
        try {
            return financeiroDAO.buscarPessoaPorId(id);
        } catch (Exception e) {
            throw new RNException("Erro ao buscar pessoa: " + e.getMessage(), e);
        }
    }
    
    public List<Pessoa> listarTodasPessoas() throws RNException {
        try {
            return financeiroDAO.listarTodasPessoas();
        } catch (Exception e) {
            throw new RNException("Erro ao listar pessoas: " + e.getMessage(), e);
        }
    }
    
    // Métodos para Cargo
    public void salvarCargo(Cargo cargo) throws RNException {
        if (cargo == null) {
            throw new RNException("Cargo não pode ser nulo");
        }
        if (cargo.getNomeCargo() == null || cargo.getNomeCargo().trim().isEmpty()) {
            throw new RNException("Nome do cargo é obrigatório");
        }
        
        try {
            if (cargo.getCargoId() == null) {
                financeiroDAO.salvarCargo(cargo);
            } else {
                financeiroDAO.atualizarCargo(cargo);
            }
        } catch (Exception e) {
            throw new RNException("Erro ao salvar cargo: " + e.getMessage(), e);
        }
    }
    
    public void excluirCargo(Cargo cargo) throws RNException {
        if (cargo == null || cargo.getCargoId() == null) {
            throw new RNException("Cargo inválido para exclusão");
        }
        
        try {
            financeiroDAO.excluirCargo(cargo);
        } catch (Exception e) {
            throw new RNException("Erro ao excluir cargo: " + e.getMessage(), e);
        }
    }
    
    public List<Cargo> listarTodosCargos() throws RNException {
        try {
            return financeiroDAO.listarTodosCargos();
        } catch (Exception e) {
            throw new RNException("Erro ao listar cargos: " + e.getMessage(), e);
        }
    }
    
    // Métodos para Vencimentos
    public void salvarVencimento(Vencimentos vencimento) throws RNException {
        if (vencimento == null) {
            throw new RNException("Vencimento não pode ser nulo");
        }
        if (vencimento.getDescricao() == null || vencimento.getDescricao().trim().isEmpty()) {
            throw new RNException("Descrição do vencimento é obrigatória");
        }
        if (vencimento.getTipo() == null) {
            throw new RNException("Tipo do vencimento é obrigatório");
        }
        if (vencimento.getValor() == null || vencimento.getValor().signum() <= 0) {
            throw new RNException("Valor do vencimento deve ser maior que zero");
        }
        
        try {
            if (vencimento.getVencimentoId() == null) {
                financeiroDAO.salvarVencimento(vencimento);
            } else {
                financeiroDAO.atualizarVencimento(vencimento);
            }
        } catch (Exception e) {
            throw new RNException("Erro ao salvar vencimento: " + e.getMessage(), e);
        }
    }
    
    public void excluirVencimento(Vencimentos vencimento) throws RNException {
        if (vencimento == null || vencimento.getVencimentoId() == null) {
            throw new RNException("Vencimento inválido para exclusão.");
        }
        
        try {
            financeiroDAO.excluirVencimento(vencimento);
        } catch (Exception e) {
            throw new RNException("Erro ao excluir vencimento: " + e.getMessage());
        }
    }

    public List<Vencimentos> listarTodosVencimentos() throws RNException {
        try {
            return financeiroDAO.listarTodosVencimentos();
        } catch (Exception e) {
            throw new RNException("Erro ao listar vencimentos: " + e.getMessage());
        }
    }
    
    // Métodos para PessoaSalarioConsolidado
    public List<PessoaSalarioConsolidado> listarPessoasSalarioConsolidado() throws RNException {
        try {
            return financeiroDAO.listarTodosPessoaSalarioConsolidado();
        } catch (Exception e) {
            throw new RNException("Erro ao listar pessoas salário consolidado: " + e.getMessage());
        }
    }

    // Método para calcular salários
    public void calcularSalarios() throws RNException {
        try {
            financeiroDAO.limparTabelaConsolidada();
            financeiroDAO.calcularSalarios();
        } catch (Exception e) {
            throw new RNException("Erro ao calcular salários: " + e.getMessage());
        }
    }
    
    // Método assíncrono para calcular salários
    public CompletableFuture<Void> calcularSalariosAssincrono() {
        return CompletableFuture.runAsync(() -> {
            try {
                financeiroDAO.calcularSalarios();
            } catch (Exception e) {
                throw new RuntimeException("Erro ao calcular salários assincronamente: " + e.getMessage(), e);
            }
        }, executorService);
    }
    
    // Método para verificar se o cálculo está em andamento
    public boolean isCalculoEmAndamento(CompletableFuture<Void> futureCalculo) {
        return futureCalculo != null && !futureCalculo.isDone();
    }
    
    // Método para limpar recursos
    public static void shutdown() {
        executorService.shutdown();
    }
}