package guru.springframework.spring7webapp.repos;

import guru.springframework.spring7webapp.domain.Author;
import org.springframework.data.repository.CrudRepository;

public interface AuthorRepo extends CrudRepository<Author, Long> {
}
