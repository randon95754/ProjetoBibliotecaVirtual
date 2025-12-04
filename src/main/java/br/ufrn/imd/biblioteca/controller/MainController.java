package br.ufrn.imd.biblioteca.controller;

import br.ufrn.imd.biblioteca.model.Book;
import br.ufrn.imd.biblioteca.model.ReadingStatus;
import br.ufrn.imd.biblioteca.service.BookService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController {

    private final BookService service = new BookService();

    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, String> colGenre;
    @FXML private TableColumn<Book, Integer> colYear;
    @FXML private TableColumn<Book, ReadingStatus> colStatus;

    private ObservableList<Book> bookData;

    @FXML
    public void initialize() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("publicationYear"));

       
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        bookData = FXCollections.observableArrayList(service.getAllBooks());
        bookTable.setItems(bookData);
    }

    @FXML
    private void handleAddBook() {
        openBookEditor(null);
    }

    @FXML
    private void handleEditBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selecione um livro para editar.");
            return;
        }

        openBookEditor(selected);
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selecione um livro para excluir.");
            return;
        }

        Alert confirm = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Deseja excluir o livro \"" + selected.getTitle() + "\"?",
                ButtonType.YES,
                ButtonType.NO
        );

        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.YES) {
            service.deleteBook(selected);
            refreshTable();
        }
    }

    private void openBookEditor(Book bookToEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/br/ufrn/imd/biblioteca/view/book-edit-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            BookEditController controller = loader.getController();
            controller.setBookService(service);
            controller.setMainController(this);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle(bookToEdit == null ? "Adicionar Livro" : "Editar Livro");
            stage.initModality(Modality.APPLICATION_MODAL);
            controller.setDialogStage(stage);

            if (bookToEdit != null) {
                controller.setBookToEdit(bookToEdit);
            }

            stage.showAndWait();

            service.saveAll();
            refreshTable();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erro ao abrir a janela de edição.");
        }
    }

    public void refreshTable() {
        bookData.setAll(service.getAllBooks());
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
