package guru.springframework.spring7webapp.services;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.repos.AuthorRepo;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepo authorRepo;

    public AuthorServiceImpl(AuthorRepo authorRepo) {
        this.authorRepo = authorRepo;
    }

    @Override
    public Iterable<Author> findAll() {
        return authorRepo.findAll();
    }
}
