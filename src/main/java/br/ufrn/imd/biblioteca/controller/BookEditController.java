package br.ufrn.imd.biblioteca.controller;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.model.ReadingStatus;
import br.ufrn.imd.biblioteca.service.BookService;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class BookEditController {

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField genreField;
    @FXML private TextField yearField;
    @FXML private ComboBox<ReadingStatus> statusCombo;

    private Stage dialogStage;
    private Book book;
    private BookService bookService;
    private MainController mainController;

    @FXML
    private void initialize() {
        statusCombo.getItems().setAll(ReadingStatus.values());
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setBookService(BookService service) {
        this.bookService = service;
    }

    public void setMainController(MainController controller) {
        this.mainController = controller;
    }

    public void setBookToEdit(Book book) {
        this.book = book;

        titleField.setText(book.getTitle());
        authorField.setText(book.getAuthor());
        genreField.setText(book.getGenre());
        yearField.setText(String.valueOf(book.getPublicationYear()));
        statusCombo.setValue(book.getStatus());
    }

    @FXML
    private void handleConfirm() {

        boolean isAdding = (book == null);

        Book oldBook = book; // salva referência ANTES de alterar

        if (isAdding) {
            book = new Book();
        }

        book.setTitle(titleField.getText());
        book.setAuthor(authorField.getText());
        book.setGenre(genreField.getText());

        try {
            book.setPublicationYear(Integer.parseInt(yearField.getText()));
        } catch (NumberFormatException ex) {
            yearField.setStyle("-fx-border-color: red;");
            return;
        }

        book.setStatus(statusCombo.getValue());

        if (isAdding) {
            bookService.addBook(book);
        } else {
            bookService.updateBook(oldBook, book); 
        }

        mainController.refreshTable();
        dialogStage.close();
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}
