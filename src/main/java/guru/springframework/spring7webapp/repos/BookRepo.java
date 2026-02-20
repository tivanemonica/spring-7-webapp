package guru.springframework.spring7webapp.repos;

import guru.springframework.spring7webapp.domain.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepo extends CrudRepository<Book, Long> {
}
