package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class SetupBanco {
    
    private static final String URL = "jdbc:postgresql://localhost:5432/projeto_financeiro";
    private static final String USER = "root";
    private static final String PASSWORD = "postgres";
    
    public static void main(String[] args) {
        System.out.println("=== SETUP DO BANCO DE DADOS ===");
        
        Connection connection = null;
        Statement statement = null;
        
        try {
            // Carregar driver PostgreSQL
            Class.forName("org.postgresql.Driver");
            System.out.println("✅ Driver PostgreSQL carregado com sucesso!");
            
            // Conectar ao banco
            System.out.println("\n🔗 Conectando ao banco de dados...");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexão estabelecida com sucesso!");
            
            // Criar statement
            statement = connection.createStatement();
            
            // Ler e executar o script SQL
            System.out.println("\n📄 Lendo script SQL...");
            String sqlScript = lerArquivoSQL("src/main/resources/database_setup.sql");
            
            if (sqlScript != null && !sqlScript.trim().isEmpty()) {
                System.out.println("✅ Script SQL carregado com sucesso!");
                
                // Dividir o script em comandos individuais
                String[] comandos = sqlScript.split(";");
                
                System.out.println("\n🔧 Executando comandos SQL...");
                int comandosExecutados = 0;
                
                for (String comando : comandos) {
                    comando = comando.trim();
                    
                    // Pular comentários e linhas vazias
                    if (comando.isEmpty() || comando.startsWith("--") || comando.startsWith("/*")) {
                        continue;
                    }
                    
                    try {
                        statement.execute(comando);
                        comandosExecutados++;
                        System.out.println("✅ Comando executado: " + 
                            (comando.length() > 50 ? comando.substring(0, 50) + "..." : comando));
                    } catch (SQLException e) {
                        // Alguns erros podem ser esperados (como tabela já existe)
                        if (e.getMessage().contains("already exists") || 
                            e.getMessage().contains("duplicate key")) {
                            System.out.println("⚠️ Aviso (esperado): " + e.getMessage());
                        } else {
                            System.err.println("❌ Erro ao executar comando: " + comando);
                            System.err.println("   Erro: " + e.getMessage());
                        }
                    }
                }
                
                System.out.println("\n✅ Setup concluído! Comandos executados: " + comandosExecutados);
                
                // Verificar se as tabelas foram criadas
                System.out.println("\n🔍 Verificando tabelas criadas...");
                verificarTabelas(statement);
                
            } else {
                System.err.println("❌ Erro: Script SQL não encontrado ou vazio!");
            }
            
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver PostgreSQL nao encontrado!");
            System.err.println("   Verifique se a dependencia postgresql esta no classpath.");
            e.printStackTrace();
            
        } catch (SQLException e) {
            System.err.println("Erro de conexao com banco de dados:");
            System.err.println("   URL: " + URL);
            System.err.println("   Usuário: " + USER);
            System.err.println("   Erro: " + e.getMessage());
            
            if (e.getMessage().contains("Connection refused")) {
                System.err.println("\nDicas para resolver:");
                System.err.println("   1. Verifique se o PostgreSQL esta rodando");
                System.err.println("   2. Verifique se a porta 5432 esta aberta");
                System.err.println("   3. Verifique se o banco 'projeto_financeiro' existe");
                System.err.println("   4. Verifique as credenciais (usuario: root, senha: postgres)");
            }
            
            e.printStackTrace();
            
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
            e.printStackTrace();
            
        } finally {
            // Fechar recursos
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
                System.out.println("\n🔒 Conexão fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
        
        System.out.println("\n=== FIM DO SETUP ===");
    }
    
    private static String lerArquivoSQL(String caminhoArquivo) {
        StringBuilder conteudo = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                conteudo.append(linha).append("\n");
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo SQL: " + e.getMessage());
            return null;
        }
        
        return conteudo.toString();
    }
    
    private static void verificarTabelas(Statement statement) {
        String[] tabelas = {"cargo", "vencimentos", "pessoa", "cargo_vencimentos", "pessoa_salario_consolidado"};
        
        for (String tabela : tabelas) {
            try {
                java.sql.ResultSet rs = statement.executeQuery("SELECT COUNT(*) FROM " + tabela);
                if (rs.next()) {
                    int count = rs.getInt(1);
                    System.out.println("✅ Tabela '" + tabela + "' existe com " + count + " registros");
                }
                rs.close();
            } catch (SQLException e) {
                System.err.println("Tabela '" + tabela + "' nao encontrada: " + e.getMessage());
            }
        }
    }
}