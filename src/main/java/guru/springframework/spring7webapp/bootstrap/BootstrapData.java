package guru.springframework.spring7webapp.bootstrap;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.domain.Publisher;
import guru.springframework.spring7webapp.repos.AuthorRepo;
import guru.springframework.spring7webapp.repos.BookRepo;
import guru.springframework.spring7webapp.repos.PublisherRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepo authorRepo;
    private final BookRepo bookRepo;
    private final PublisherRepo publisherRepo;

    public BootstrapData(AuthorRepo authorRepo, BookRepo bookRepo, PublisherRepo publisherRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
        this.publisherRepo = publisherRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        Author sydney = new Author();
        sydney.setFirstName("Sydney");
        sydney.setLastName("Sheldon");

        Book nlf = new Book();
        nlf.setTitle("Nothing Lasts Forever");
        nlf.setIsbn("246810");

        Author sydneySaved = authorRepo.save(sydney);
        Book nlfSaved = bookRepo.save(nlf);

        Author rod = new Author();
        rod.setFirstName("Rod");
        rod.setLastName("Johnson");

        Book noEJB = new Book();
        noEJB.setTitle("J2EE Development without EJB");
        noEJB.setIsbn("7891011");

        Author rodSaved = authorRepo.save(rod);
        Book noEJBSaved = bookRepo.save(noEJB);

        sydneySaved.getBooks().add(nlfSaved);
        rodSaved.getBooks().add(noEJBSaved);
        nlfSaved.getAuthors().add(sydneySaved);
        noEJBSaved.getAuthors().add(rodSaved);

        Publisher publisher = new Publisher();
        publisher.setPublisherName("My Publisher");
        publisher.setAddress("534 DeBeer");
        publisher.setCity("Pretoria");
        publisher.setState("Gauteng");
        publisher.setZip("2009");
        Publisher savedPublisher = publisherRepo.save(publisher);

        nlfSaved.setPublisher(savedPublisher);
        noEJBSaved.setPublisher(savedPublisher);

        authorRepo.save(sydneySaved);
        authorRepo.save(rodSaved);
        bookRepo.save(nlfSaved);
        bookRepo.save(noEJBSaved);

        System.out.println("In Bootstrap");
        System.out.println("Author Count: " + authorRepo.count());
        System.out.println("Book Count: " + bookRepo.count());


        System.out.println("Publisher count: " + publisherRepo.count());
    }
}
