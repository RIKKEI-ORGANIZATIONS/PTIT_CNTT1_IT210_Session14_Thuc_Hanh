package org.example.banking.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.banking.entity.TransactionLog;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionLogRepository {

    @PersistenceContext
    private EntityManager entityManager;

    private Session getSession() {
        return entityManager.unwrap(Session.class);
    }

    public void saveLog(TransactionLog log) {
        getSession().persist(log);
    }

    public List<TransactionLog> findAll() {
        return getSession()
                .createQuery("FROM TransactionLog", TransactionLog.class)
                .list();
    }
}