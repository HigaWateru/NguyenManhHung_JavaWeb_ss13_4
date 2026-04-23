package demo.ss13_4.repository.impl;

import demo.ss13_4.model.Medicine;
import demo.ss13_4.repository.MedicineRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.time.LocalDate;
import java.util.List;

public class MedicineRepositoryImpl implements MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        try (Session session = sessionFactory.openSession()) {
            Query<Medicine> query = session.createQuery("FROM Medicine m WHERE m.expiryDate < :currentDate", Medicine.class);
            query.setParameter("currentDate", currentDate);
            return query.getResultList();
        }
    }
}
