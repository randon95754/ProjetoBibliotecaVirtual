package br.ufrn.imd.biblioteca.service;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.repository.BookRepository;
import java.util.List;

public class BookService {

    private List<Book> books;
    private final BookRepository repository = new BookRepository();

    public BookService() {
        this.books = repository.loadAll(); // Carrega JSON
    }

    public List<Book> getAllBooks() {
        return this.books;
    }

    public void addBook(Book book) {
        this.books.add(book);
        repository.saveAll(this.books);
    }

    public void deleteBook(Book book) {
        this.books.remove(book);
        repository.saveAll(this.books);
    }

  
    public void updateBook(Book oldBook, Book newBook) {
        int idx = books.indexOf(oldBook);
        if (idx >= 0) {
            books.set(idx, newBook);
            repository.saveAll(this.books);
        }
    }

    public void saveAll() {
        repository.saveAll(this.books);
    }
}
