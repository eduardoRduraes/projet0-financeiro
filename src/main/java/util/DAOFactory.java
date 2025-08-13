package util;

import usuario.UsuarioDAOHibernate;
import financeiro.FinanceiroDAO;
import financeiro.FinanceiroDAOHibernate;

public class DAOFactory {
    public static UsuarioDAOHibernate criarUsuarioDAO() {
        UsuarioDAOHibernate usuarioDAO = new UsuarioDAOHibernate();
        usuarioDAO.setSession(HibernateUtil.getSessionFactory().getCurrentSession());
        return usuarioDAO;
    }
    
    public static FinanceiroDAO criarFinanceiroDAO() {
        return new FinanceiroDAOHibernate();
    }
}
