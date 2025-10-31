package controllers;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Concert;

public class ConcertController {
    @FXML private TableView<Concert> table;
    @FXML private TableColumn<Concert, String> dateColumn;
    @FXML private TableColumn<Concert, String> cityColumn;
    @FXML private TableColumn<Concert, String> venueColumn;
    @FXML private TableColumn<Concert, Integer> royaltyColumn;
    @FXML private TableColumn<Concert, Integer> expensesColumn;
    @FXML private TableColumn<Concert, Integer> profitColumn;

    @FXML private DatePicker datePicker;
    @FXML private TextField cityField;
    @FXML private TextField venueField;
    @FXML private TextField royaltyField;
    @FXML private TextField expensesField;

    private Concert selectedConcert;

    @FXML
    public void initialize() {
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        venueColumn.setCellValueFactory(new PropertyValueFactory<>("venue"));
        royaltyColumn.setCellValueFactory(new PropertyValueFactory<>("royalty"));
        expensesColumn.setCellValueFactory(new PropertyValueFactory<>("expenses"));
        profitColumn.setCellValueFactory(new PropertyValueFactory<>("profit"));

        refreshTable();

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> onRowSelected(newSel)
        );
    }

    private void refreshTable() {
        ObservableList<Concert> list = Database.getConcerts();
        table.setItems(list);
    }

    private void onRowSelected(Concert c) {
        selectedConcert = c;
        if (c != null) {
            datePicker.getEditor().setText(c.getDate());
            cityField.setText(c.getCity());
            venueField.setText(c.getVenue());
            royaltyField.setText(String.valueOf(c.getRoyalty()));
            expensesField.setText(String.valueOf(c.getExpenses()));
        }
    }

    @FXML
    private void onAddClick() {
        if (datePicker.getValue() == null || cityField.getText().isEmpty()) return;
        Database.addConcert(
                datePicker.getValue().toString(),
                cityField.getText(),
                venueField.getText(),
                parseIntSafe(royaltyField.getText()),
                parseIntSafe(expensesField.getText())
        );
        refreshTable();
    }

    @FXML
    private void onEditClick() {
        if (selectedConcert == null) return;
        Database.updateConcert(
                selectedConcert.getId(),
                datePicker.getValue().toString(),
                cityField.getText(),
                venueField.getText(),
                parseIntSafe(royaltyField.getText()),
                parseIntSafe(expensesField.getText())
        );
        refreshTable();
    }

    @FXML
    private void onDeleteClick() {
        if (selectedConcert == null) return;
        Database.deleteConcert(selectedConcert.getId());
        refreshTable();
    }

    private int parseIntSafe(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
}
