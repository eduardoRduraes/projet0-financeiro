package financeiro;

import util.DAOException;
import java.util.List;

public interface FinanceiroDAO {
    
    // Métodos para Pessoa
    void salvarPessoa(Pessoa pessoa) throws DAOException;
    void atualizarPessoa(Pessoa pessoa) throws DAOException;
    void excluirPessoa(Pessoa pessoa) throws DAOException;
    Pessoa buscarPessoaPorId(Integer id) throws DAOException;
    List<Pessoa> listarTodasPessoas() throws DAOException;
    
    // Métodos para Cargo
    void salvarCargo(Cargo cargo) throws DAOException;
    void atualizarCargo(Cargo cargo) throws DAOException;
    void excluirCargo(Cargo cargo) throws DAOException;
    Cargo buscarCargoPorId(Integer id) throws DAOException;
    List<Cargo> listarTodosCargos() throws DAOException;
    
    // Métodos para Vencimentos
    void salvarVencimento(Vencimentos vencimento) throws DAOException;
    void atualizarVencimento(Vencimentos vencimento) throws DAOException;
    void excluirVencimento(Vencimentos vencimento) throws DAOException;
    Vencimentos buscarVencimentoPorId(Integer id) throws DAOException;
    List<Vencimentos> listarTodosVencimentos() throws DAOException;
    
    // Métodos para CargoVencimentos
    void salvarCargoVencimento(CargoVencimentos cargoVencimento) throws DAOException;
    void excluirCargoVencimento(CargoVencimentos cargoVencimento) throws DAOException;
    List<CargoVencimentos> listarCargoVencimentosPorCargo(Integer cargoId) throws DAOException;
    
    // Métodos para PessoaSalarioConsolidado
    void salvarPessoaSalarioConsolidado(PessoaSalarioConsolidado pessoaSalario) throws DAOException;
    void atualizarPessoaSalarioConsolidado(PessoaSalarioConsolidado pessoaSalario) throws DAOException;
    void excluirPessoaSalarioConsolidado(Integer pessoaId) throws DAOException;
    PessoaSalarioConsolidado buscarPessoaSalarioConsolidadoPorId(Integer pessoaId) throws DAOException;
    List<PessoaSalarioConsolidado> listarTodosPessoaSalarioConsolidado() throws DAOException;
    
    // Método para limpar tabela consolidada
    void limparTabelaConsolidada() throws DAOException;
    
    // Método para calcular salários
    void calcularSalarios() throws DAOException;
}