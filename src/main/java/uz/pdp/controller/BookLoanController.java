package uz.pdp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.pdp.entity.BookLoan;
import uz.pdp.service.BookLoanService;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class BookLoanController {
    private final BookLoanService bookLoanService;

    @PostMapping("/borrow")
    public BookLoan borrowBook(@RequestParam Long bookId,
                               @RequestParam String borrowerName,
                               @RequestParam String borrowerEmail) {
        return bookLoanService.borrowBook(bookId, borrowerName, borrowerEmail);
    }

    @PutMapping("/{loanId}/return")
    public BookLoan returnBook(@PathVariable Long loanId) {
        return bookLoanService.returnBook(loanId);
    }

    @GetMapping
    public List<BookLoan> getAllLoans() {
        return bookLoanService.getAllLoans();
    }
}
