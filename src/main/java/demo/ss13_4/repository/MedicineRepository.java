package demo.ss13_4.repository;

import demo.ss13_4.model.Medicine;

import java.time.LocalDate;
import java.util.List;

public interface MedicineRepository {
    List<Medicine> findExpiredMedicines(LocalDate currentDate);
}
