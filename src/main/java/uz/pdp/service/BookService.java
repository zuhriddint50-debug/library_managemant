package uz.pdp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.dto.BookDTO;
import uz.pdp.entity.Author;
import uz.pdp.entity.Book;
import uz.pdp.repository.AuthorRepository;
import uz.pdp.repository.BookRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public Book createBook(Book book, Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Muallif topilmadi: " + authorId));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kitob topilmadi: " + id));
    }

    public Book updateBook(Long id, Book book, Long authorId) {
        Book oldBook = getBookById(id);
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Muallif topilmadi: " + authorId));

        oldBook.setTitle(book.getTitle());
        oldBook.setIsbn(book.getIsbn());
        oldBook.setPublishYear(book.getPublishYear());
        oldBook.setAvailableCopies(book.getAvailableCopies());
        oldBook.setAuthor(author);

        return bookRepository.save(oldBook);
    }

    public void deleteBook(Long id) {
        bookRepository.delete(getBookById(id));
    }

    public List<Book> searchBooks(String title) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    public List<BookDTO> getBooksAsDTO() {
        return bookRepository.findAll().stream().map(book -> {
            BookDTO dto = new BookDTO();
            dto.setId(book.getId());
            dto.setTitle(book.getTitle());
            dto.setIsbn(book.getIsbn());
            dto.setPublishYear(book.getPublishYear());
            dto.setAvailableCopies(book.getAvailableCopies());
            dto.setAuthorName(book.getAuthor() == null ? null : book.getAuthor().getFullName());
            return dto;
        }).toList();
    }
}
