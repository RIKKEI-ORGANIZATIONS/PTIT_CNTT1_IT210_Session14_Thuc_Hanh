package org.example.banking.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.banking.entity.Account;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountRepository {

    @PersistenceContext
    private EntityManager entityManager;

    private Session getSession() {
        return entityManager.unwrap(Session.class);
    }

    public Account findById(Long id) {
        return getSession().find(Account.class, id);
    }

    public List<Account> findAll() {

        return getSession()
                .createQuery("FROM Account", Account.class)
                .list();
    }

    public void save(Account account) {
        getSession().persist(account);
    }

    public void update(Account account) {
        getSession().merge(account);
    }
}