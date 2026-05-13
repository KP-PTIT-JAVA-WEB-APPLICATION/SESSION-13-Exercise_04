package com.pharmacy.repository;

import com.pharmacy.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {

        Session session = sessionFactory.getCurrentSession();

        String hql =
                "FROM Medicine m " +
                "WHERE m.expiryDate < :currentDate";

        Query<Medicine> query =
                session.createQuery(hql, Medicine.class);

        // Truyền tham số an toàn
        query.setParameter("currentDate", currentDate);

        return query.getResultList();
    }
}