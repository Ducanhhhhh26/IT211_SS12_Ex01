package springboot.ex01;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookService() {
        // seed with sample data
        books.add(new Book(idGenerator.getAndIncrement(), "Clean Code", "Robert C. Martin", 30.0));
        books.add(new Book(idGenerator.getAndIncrement(), "Effective Java", "Joshua Bloch", 45.0));
    }

    public List<Book> getAll() {
        return new ArrayList<>(books);
    }

    public Optional<Book> getById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book create(Book book) {
        Long id = idGenerator.getAndIncrement();
        book.setId(id);
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book book) {
        Optional<Book> existing = getById(id);
        existing.ifPresent(b -> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setPrice(book.getPrice());
        });
        return existing;
    }

    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}

