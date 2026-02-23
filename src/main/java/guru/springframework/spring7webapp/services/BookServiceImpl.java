package guru.springframework.spring7webapp.services;

import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.repos.BookRepo;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepo bookRepo;

    public BookServiceImpl(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    @Override
    public Iterable<Book> findAll() {
        return bookRepo.findAll();
    }
}
