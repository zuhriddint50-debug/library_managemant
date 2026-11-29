package uz.pdp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.entity.Author;
import uz.pdp.repository.AuthorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Muallif topilmadi: " + id));
    }

    public Author updateAuthor(Long id, Author author) {
        Author oldAuthor = getAuthorById(id);
        oldAuthor.setFullName(author.getFullName());
        oldAuthor.setCountry(author.getCountry());
        return authorRepository.save(oldAuthor);
    }

    public void deleteAuthor(Long id) {
        authorRepository.delete(getAuthorById(id));
    }
}
