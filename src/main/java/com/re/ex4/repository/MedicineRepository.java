package com.example.repository;

import com.re.ex4.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        query.setParameter("currentDate", currentDate);

        return query.list();
    }
}