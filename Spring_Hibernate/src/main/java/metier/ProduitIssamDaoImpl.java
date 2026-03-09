package metier;

import dao.IDao;
import entities.ProduitIssam;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class ProduitIssamDaoImpl implements IDao<ProduitIssam> {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    @Transactional
    public boolean create(ProduitIssam produit) {
        getSession().save(produit);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(ProduitIssam produit) {
        getSession().delete(produit);
        return true;
    }

    @Override
    @Transactional
    public boolean update(ProduitIssam produit) {
        getSession().update(produit);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public ProduitIssam findById(int id) {
        return getSession().get(ProduitIssam.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduitIssam> findAll() {
        return getSession()
                .createQuery("from ProduitIssam", ProduitIssam.class)
                .list();
    }
}