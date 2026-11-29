package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.BookLoan;

public interface BookLoanRepository extends JpaRepository<BookLoan, Long> {
}
