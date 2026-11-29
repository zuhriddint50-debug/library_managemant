package uz.pdp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.entity.Book;
import uz.pdp.entity.BookLoan;
import uz.pdp.entity.LoanStatus;
import uz.pdp.repository.BookLoanRepository;
import uz.pdp.repository.BookRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookLoanService {
    private final BookLoanRepository bookLoanRepository;
    private final BookRepository bookRepository;

    @Transactional
    public BookLoan borrowBook(Long bookId, String borrowerName, String borrowerEmail) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Kitob topilmadi: " + bookId));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Bu kitobdan hozir nusxa qolmagan");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BookLoan loan = new BookLoan();
        loan.setBook(book);
        loan.setBorrowerName(borrowerName);
        loan.setBorrowerEmail(borrowerEmail);
        loan.setLoanDate(LocalDate.now());
        loan.setStatus(LoanStatus.BORROWED);

        return bookLoanRepository.save(loan);
    }

    @Transactional
    public BookLoan returnBook(Long loanId) {
        BookLoan loan = bookLoanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Ijara yozuvi topilmadi: " + loanId));

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new RuntimeException("Bu kitob oldin qaytarilgan");
        }

        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        loan.setStatus(LoanStatus.RETURNED);
        loan.setReturnDate(LocalDate.now());
        return bookLoanRepository.save(loan);
    }

    public List<BookLoan> getAllLoans() {
        return bookLoanRepository.findAll();
    }
}
