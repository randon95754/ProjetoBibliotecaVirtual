package br.ufrn.imd.biblioteca.repository;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.model.ReadingStatus;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private final String FILE_PATH = "library_data.json"; 

    public List<Book> loadAll() {
        

        System.out.println("DEBUG: Tentando carregar dados de " + FILE_PATH);
        
        
        List<Book> mockData = new ArrayList<>();
        mockData.add(new Book("Clean Code", "Robert C. Martin", "Programação", 2008, ReadingStatus.LIDO));
        mockData.add(new Book("The Lord of the Rings", "J. R. R. Tolkien", "Fantasia", 1954, ReadingStatus.EM_LEITURA));
        mockData.add(new Book("1984", "George Orwell", "Distopia", 1949, ReadingStatus.NAO_LIDO));

        return mockData;
    }


    public void saveAll(List<Book> books) {

        System.out.println("DEBUG: Salvando " + books.size() + " livros em " + FILE_PATH);
    }
}