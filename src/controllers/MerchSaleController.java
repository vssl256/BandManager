package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.MerchSale;

import java.time.format.DateTimeFormatter;

public class MerchSaleController {
    @FXML private TableView<MerchSale> table;
    @FXML private TableColumn<MerchSale, String> concertColumn;
    @FXML private TableColumn<MerchSale, String> merchColumn;
    @FXML private TableColumn<MerchSale, Integer> quantityColumn;
    @FXML private TableColumn<MerchSale, String> dateColumn;

    @FXML private TextField concertIdField;
    @FXML private TextField merchIdField;
    @FXML private TextField quantityField;
    @FXML private DatePicker datePicker;

    private final ObservableList<MerchSale> data = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        concertColumn.setCellValueFactory(v -> new javafx.beans.property.SimpleStringProperty(v.getValue().getConcertName()));
        merchColumn.setCellValueFactory(v -> new javafx.beans.property.SimpleStringProperty(v.getValue().getMerchandiseName()));
        quantityColumn.setCellValueFactory(v -> new javafx.beans.property.SimpleIntegerProperty(v.getValue().getQuantity()).asObject());
        dateColumn.setCellValueFactory(v -> new javafx.beans.property.SimpleStringProperty(v.getValue().getDate()));

        refresh();

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> onRowSelected(newSel));
    }

    private void onRowSelected(MerchSale sale) {
        if (sale != null) {
            concertIdField.setText(String.valueOf(sale.getConcertId()));
            merchIdField.setText(String.valueOf(sale.getMerchandiseId()));
            quantityField.setText(String.valueOf(sale.getQuantity()));

            if (sale.getDate() != null && !sale.getDate().isEmpty()) {
                try {
                    datePicker.setValue(java.time.LocalDate.parse(sale.getDate()));
                } catch (Exception ignored) {
                    datePicker.setValue(null);
                }
            } else {
                datePicker.setValue(null);
            }
        }
    }

    private void refresh() {
        data.setAll(Database.getMerchSales());
        table.setItems(data);
    }

    @FXML
    private void onAddClick() {
        try {
            int concertId = Integer.parseInt(concertIdField.getText());
            int merchId = Integer.parseInt(merchIdField.getText());
            int quantity = Integer.parseInt(quantityField.getText());
            String date = datePicker.getValue() != null
                    ? datePicker.getValue().format( DateTimeFormatter.ISO_LOCAL_DATE)
                    : "";
            Database.insertMerchSale(new MerchSale(concertId, merchId, quantity, date));
            refresh();
        } catch (Exception e) {
            showError("Неверный формат данных");
        }
    }

    @FXML
    private void onEditClick() {
        try {
            int concertId = Integer.parseInt(concertIdField.getText());
            int merchId = Integer.parseInt(merchIdField.getText());
            int quantity = Integer.parseInt(quantityField.getText());
            String date = datePicker.getValue() != null
                    ? datePicker.getValue().format(DateTimeFormatter.ISO_LOCAL_DATE)
                    : "";
            Database.updateMerchSale(new MerchSale(concertId, merchId, quantity, date));
            refresh();
        } catch (Exception e) {
            showError("Ошибка обновления записи");
        }
    }

    @FXML
    private void onDeleteClick() {
        try {
            int concertId = Integer.parseInt(concertIdField.getText());
            int merchId = Integer.parseInt(merchIdField.getText());
            Database.deleteMerchSale(concertId, merchId);
            refresh();
        } catch (Exception e) {
            showError("Ошибка удаления записи");
        }
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
