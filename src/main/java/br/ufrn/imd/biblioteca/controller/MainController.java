package br.ufrn.imd.biblioteca.controller;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.service.BookService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;

public class MainController {
    
    
    private final BookService service = new BookService();
    
    @FXML
    private TableView<Book> bookTable;

    
    private ObservableList<Book> bookData;

    @FXML
    public void initialize() {
    
        bookData = FXCollections.observableArrayList(service.getAllBooks());
        
    
        bookTable.setItems(bookData);
        
    
    }

    
    @FXML
    private void handleAddBook() {
        
        System.out.println("DEBUG: Botão 'Adicionar Livro' clicado. Abrir nova janela...");
        
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Status do Projeto");
        alert.setHeaderText(null);
        alert.setContentText("Funcionalidade de ADICIONAR LIVRO será implementada na próxima fase.");
        alert.showAndWait();
    }
    
    
}