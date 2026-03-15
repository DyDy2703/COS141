package ptud.j2ee.service;

import org.springframework.stereotype.Service;
import ptud.j2ee.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private int nextId = 1;
    public List<Book> getAllBooks() { return books;}
    public Optional<Book> getBookById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst();
    }
    public void addBook(Book book){
        book.setId(nextId++);
        books.add(book);
    }
    public void updateBook(Book updateBook) {
        books.stream().filter(book -> book.getId() == updateBook.getId())
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updateBook.getTitle());
                    book.setAuthor(updateBook.getAuthor());
                });
    }
    public void deleteBook(int id){
        books.removeIf(book -> book.getId() == id);
    }
}
