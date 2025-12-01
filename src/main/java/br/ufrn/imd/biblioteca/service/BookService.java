package br.ufrn.imd.biblioteca.service;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.repository.BookRepository;
import java.util.List;

public class BookService {
    
    
    private List<Book> books;
    
    
    private final BookRepository repository = new BookRepository();

    public BookService() {
        
        this.books = repository.loadAll(); 
    }

    /**
     * Retorna a lista completa de livros.
     */
    public List<Book> getAllBooks() {
        return this.books;
    }

    /**
     * Adiciona um novo livro e salva a coleção.
     */
    public void addBook(Book book) {
        this.books.add(book);
        repository.saveAll(this.books);
    }
    
    /**
     * Exclui um livro da lista e salva a coleção.
     */
    public void deleteBook(Book book) {
        this.books.remove(book);
        repository.saveAll(this.books);
    }

    /**
     * Atualiza um livro existente (assumindo que o objeto 'book'
     * já está na lista e foi editado) e salva a coleção.
     * Esta é uma simplificação para o Checkpoint 1.
     */
    public void updateBook() {
        repository.saveAll(this.books);
    }


}