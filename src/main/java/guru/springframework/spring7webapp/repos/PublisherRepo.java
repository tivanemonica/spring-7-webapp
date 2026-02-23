package guru.springframework.spring7webapp.repos;

import guru.springframework.spring7webapp.domain.Publisher;
import org.springframework.data.repository.CrudRepository;

public interface PublisherRepo extends CrudRepository<Publisher, Long> {
}
