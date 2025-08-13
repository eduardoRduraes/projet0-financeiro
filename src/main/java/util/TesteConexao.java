package util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class TesteConexao {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE DE CONEXÃO COM BANCO DE DADOS ===");
        
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        
        try {
            // Obter SessionFactory
            System.out.println("1. Obtendo SessionFactory...");
            sessionFactory = HibernateUtil.getSessionFactory();
            System.out.println("✅ SessionFactory criada com sucesso!");
            
            // Abrir sessão
            System.out.println("\n2. Abrindo sessão...");
            session = sessionFactory.openSession();
            System.out.println("✅ Sessão aberta com sucesso!");
            
            // Iniciar transação
            System.out.println("\n3. Iniciando transação...");
            transaction = session.beginTransaction();
            System.out.println("✅ Transação iniciada com sucesso!");
            
            // Testar consulta simples
            System.out.println("\n4. Testando consulta SQL...");
            Query query = session.createNativeQuery("SELECT 1 as teste");
            Object result = query.getSingleResult();
            System.out.println("✅ Consulta executada com sucesso! Resultado: " + result);
            
            // Verificar se as tabelas existem
            System.out.println("\n5. Verificando estrutura do banco...");
            
            // Verificar tabela pessoa
            try {
                Query pessoaQuery = session.createNativeQuery("SELECT COUNT(*) FROM pessoa");
                Object pessoaCount = pessoaQuery.getSingleResult();
                System.out.println("✅ Tabela 'pessoa' existe. Registros: " + pessoaCount);
            } catch (Exception e) {
                System.out.println("⚠️ Tabela 'pessoa' não encontrada: " + e.getMessage());
            }
            
            // Verificar tabela cargo
            try {
                Query cargoQuery = session.createNativeQuery("SELECT COUNT(*) FROM cargo");
                Object cargoCount = cargoQuery.getSingleResult();
                System.out.println("✅ Tabela 'cargo' existe. Registros: " + cargoCount);
            } catch (Exception e) {
                System.out.println("⚠️ Tabela 'cargo' não encontrada: " + e.getMessage());
            }
            
            // Verificar tabela vencimentos
            try {
                Query vencimentosQuery = session.createNativeQuery("SELECT COUNT(*) FROM vencimentos");
                Object vencimentosCount = vencimentosQuery.getSingleResult();
                System.out.println("✅ Tabela 'vencimentos' existe. Registros: " + vencimentosCount);
            } catch (Exception e) {
                System.out.println("⚠️ Tabela 'vencimentos' não encontrada: " + e.getMessage());
            }
            
            // Verificar tabela cargo_vencimentos
            try {
                Query cargoVencimentosQuery = session.createNativeQuery("SELECT COUNT(*) FROM cargo_vencimentos");
                Object cargoVencimentosCount = cargoVencimentosQuery.getSingleResult();
                System.out.println("✅ Tabela 'cargo_vencimentos' existe. Registros: " + cargoVencimentosCount);
            } catch (Exception e) {
                System.out.println("⚠️ Tabela 'cargo_vencimentos' não encontrada: " + e.getMessage());
            }
            
            // Verificar tabela pessoa_salario_consolidado
            try {
                Query consolidadoQuery = session.createNativeQuery("SELECT COUNT(*) FROM pessoa_salario_consolidado");
                Object consolidadoCount = consolidadoQuery.getSingleResult();
                System.out.println("✅ Tabela 'pessoa_salario_consolidado' existe. Registros: " + consolidadoCount);
            } catch (Exception e) {
                System.out.println("⚠️ Tabela 'pessoa_salario_consolidado' não encontrada: " + e.getMessage());
            }
            
            // Commit da transação
            transaction.commit();
            System.out.println("\n✅ CONEXÃO COM BANCO DE DADOS FUNCIONANDO PERFEITAMENTE!");
            
        } catch (Exception e) {
            System.err.println("\n❌ ERRO NA CONEXÃO COM BANCO DE DADOS:");
            System.err.println("Tipo: " + e.getClass().getSimpleName());
            System.err.println("Mensagem: " + e.getMessage());
            
            if (e.getCause() != null) {
                System.err.println("Causa: " + e.getCause().getMessage());
            }
            
            // Rollback em caso de erro
            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception rollbackEx) {
                    System.err.println("Erro no rollback: " + rollbackEx.getMessage());
                }
            }
            
            e.printStackTrace();
            
        } finally {
            // Fechar recursos
            if (session != null) {
                try {
                    session.close();
                    System.out.println("\n🔒 Sessão fechada.");
                } catch (Exception e) {
                    System.err.println("Erro ao fechar sessão: " + e.getMessage());
                }
            }
        }
        
        System.out.println("\n=== FIM DO TESTE DE CONEXÃO ===");
    }
}