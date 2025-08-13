package financeiro;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.DAOException;
import util.HibernateUtil;

import java.math.BigDecimal;
import java.util.List;

public class FinanceiroDAOHibernate implements FinanceiroDAO {
    
    // Métodos para Pessoa
    @Override
    public void salvarPessoa(Pessoa pessoa) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(pessoa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao salvar pessoa: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void atualizarPessoa(Pessoa pessoa) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(pessoa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao atualizar pessoa: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluirPessoa(Pessoa pessoa) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(pessoa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao excluir pessoa: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Pessoa buscarPessoaPorId(Integer id) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Pessoa pessoa = session.get(Pessoa.class, id);
            transaction.commit();
            return pessoa;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao buscar pessoa: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Pessoa> listarTodasPessoas() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Query<Pessoa> query = session.createQuery("FROM Pessoa p LEFT JOIN FETCH p.cargo");
            List<Pessoa> pessoas = query.list();
            transaction.commit();
            return pessoas;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao listar pessoas: " + e.getMessage(), e);
        }
    }
    
    // Métodos para Cargo
    @Override
    public void salvarCargo(Cargo cargo) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(cargo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao salvar cargo: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void atualizarCargo(Cargo cargo) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(cargo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao atualizar cargo: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluirCargo(Cargo cargo) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(cargo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao excluir cargo: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Cargo buscarCargoPorId(Integer id) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Cargo cargo = session.get(Cargo.class, id);
            transaction.commit();
            return cargo;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao buscar cargo: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Cargo> listarTodosCargos() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Query<Cargo> query = session.createQuery("FROM Cargo");
            List<Cargo> cargos = query.list();
            transaction.commit();
            return cargos;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao listar cargos: " + e.getMessage(), e);
        }
    }
    
    // Métodos para Vencimentos
    @Override
    public void salvarVencimento(Vencimentos vencimento) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(vencimento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao salvar vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void atualizarVencimento(Vencimentos vencimento) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(vencimento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao atualizar vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluirVencimento(Vencimentos vencimento) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(vencimento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao excluir vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Vencimentos buscarVencimentoPorId(Integer id) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Vencimentos vencimento = session.get(Vencimentos.class, id);
            transaction.commit();
            return vencimento;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao buscar vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Vencimentos> listarTodosVencimentos() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Query<Vencimentos> query = session.createQuery("FROM Vencimentos");
            List<Vencimentos> vencimentos = query.list();
            transaction.commit();
            return vencimentos;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao listar vencimentos: " + e.getMessage(), e);
        }
    }
    
    // Métodos para CargoVencimentos
    @Override
    public void salvarCargoVencimento(CargoVencimentos cargoVencimento) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(cargoVencimento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao salvar cargo vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluirCargoVencimento(CargoVencimentos cargoVencimento) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(cargoVencimento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao excluir cargo vencimento: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<CargoVencimentos> listarCargoVencimentosPorCargo(Integer cargoId) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Query<CargoVencimentos> query = session.createQuery(
                "FROM CargoVencimentos cv LEFT JOIN FETCH cv.vencimento WHERE cv.cargo.cargoId = :cargoId");
            query.setParameter("cargoId", cargoId);
            List<CargoVencimentos> cargoVencimentos = query.list();
            transaction.commit();
            return cargoVencimentos;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao listar cargo vencimentos: " + e.getMessage(), e);
        }
    }
    
    // Métodos para PessoaSalarioConsolidado
    @Override
    public void salvarPessoaSalarioConsolidado(PessoaSalarioConsolidado pessoaSalario) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(pessoaSalario);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao salvar pessoa salário consolidado: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void atualizarPessoaSalarioConsolidado(PessoaSalarioConsolidado pessoaSalario) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(pessoaSalario);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao atualizar pessoa salário consolidado: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluirPessoaSalarioConsolidado(Integer pessoaId) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            PessoaSalarioConsolidado pessoaSalario = session.get(PessoaSalarioConsolidado.class, pessoaId);
            if (pessoaSalario != null) {
                session.delete(pessoaSalario);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao excluir pessoa salário consolidado: " + e.getMessage(), e);
        }
    }
    
    @Override
    public PessoaSalarioConsolidado buscarPessoaSalarioConsolidadoPorId(Integer pessoaId) throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            PessoaSalarioConsolidado pessoaSalario = session.get(PessoaSalarioConsolidado.class, pessoaId);
            transaction.commit();
            return pessoaSalario;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao buscar pessoa salário consolidado: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<PessoaSalarioConsolidado> listarTodosPessoaSalarioConsolidado() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Query<PessoaSalarioConsolidado> query = session.createQuery("FROM PessoaSalarioConsolidado ORDER BY nomePessoa");
            List<PessoaSalarioConsolidado> pessoas = query.list();
            transaction.commit();
            return pessoas;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao listar pessoas salário consolidado: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void limparTabelaConsolidada() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.createQuery("DELETE FROM PessoaSalarioConsolidado").executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao limpar tabela consolidada: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void calcularSalarios() throws DAOException {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            // Primeiro, limpa a tabela consolidada
            session.createQuery("DELETE FROM PessoaSalarioConsolidado").executeUpdate();
            
            // Busca todas as pessoas com seus cargos
            @SuppressWarnings("unchecked")
            List<Pessoa> pessoas = session.createQuery("FROM Pessoa p LEFT JOIN FETCH p.cargo").list();
            
            for (Pessoa pessoa : pessoas) {
                if (pessoa.getCargo() != null) {
                    // Calcula o salário da pessoa
                    BigDecimal salarioTotal = BigDecimal.ZERO;
                    
                    // Busca todos os vencimentos do cargo da pessoa
                    @SuppressWarnings("unchecked")
                    List<CargoVencimentos> cargoVencimentos = session.createQuery(
                        "FROM CargoVencimentos cv LEFT JOIN FETCH cv.vencimento WHERE cv.cargo.cargoId = :cargoId")
                        .setParameter("cargoId", pessoa.getCargo().getCargoId())
                        .list();
                    
                    for (CargoVencimentos cv : cargoVencimentos) {
                        Vencimentos vencimento = cv.getVencimento();
                        if (vencimento.getTipo() == Vencimentos.TipoVencimento.CREDITO) {
                            salarioTotal = salarioTotal.add(vencimento.getValor());
                        } else if (vencimento.getTipo() == Vencimentos.TipoVencimento.DEBITO) {
                            salarioTotal = salarioTotal.subtract(vencimento.getValor());
                        }
                    }
                    
                    // Cria o registro consolidado
                    PessoaSalarioConsolidado consolidado = new PessoaSalarioConsolidado(
                        pessoa.getPessoaId(),
                        pessoa.getNomePessoa(),
                        pessoa.getCargo().getNomeCargo(),
                        salarioTotal
                    );
                    
                    session.save(consolidado);
                }
            }
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new DAOException("Erro ao calcular salários: " + e.getMessage(), e);
        }
    }
}