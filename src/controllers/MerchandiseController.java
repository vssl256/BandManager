package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Merchandise;

public class MerchandiseController {
    @FXML private TableView<Merchandise> table;
    @FXML private TableColumn<Merchandise, String> nameColumn;
    @FXML private TableColumn<Merchandise, String> typeColumn;
    @FXML private TableColumn<Merchandise, String> sizeColumn;
    @FXML private TableColumn<Merchandise, String> colorColumn;
    @FXML private TableColumn<Merchandise, Integer> costColumn;
    @FXML private TableColumn<Merchandise, Integer> sellColumn;
    @FXML private TableColumn<Merchandise, Integer> stockColumn;
    @FXML private TableColumn<Merchandise, Integer> profitColumn;

    @FXML private TextField nameField;
    @FXML private TextField typeField;
    @FXML private TextField sizeField;
    @FXML private TextField colorField;
    @FXML private TextField costField;
    @FXML private TextField sellField;
    @FXML private TextField stockField;

    private Merchandise selected;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("size"));
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("color"));
        costColumn.setCellValueFactory(new PropertyValueFactory<>("costPrice"));
        sellColumn.setCellValueFactory(new PropertyValueFactory<>("sellPrice"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("currentStock"));
        profitColumn.setCellValueFactory(new PropertyValueFactory<>("profitPerItem"));

        refreshTable();

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> onRowSelected(newSel)
        );
    }

    private void refreshTable() {
        table.setItems(Database.getMerch());
    }

    private void onRowSelected(Merchandise m) {
        selected = m;
        if (m != null) {
            nameField.setText(m.getName());
            typeField.setText(m.getType());
            sizeField.setText(m.getSize());
            colorField.setText(m.getColor());
            costField.setText(String.valueOf(m.getCostPrice()));
            sellField.setText(String.valueOf(m.getSellPrice()));
            stockField.setText(String.valueOf(m.getCurrentStock()));
        }
    }

    @FXML
    private void onAddClick() {
        Database.addMerch(
                nameField.getText(),
                typeField.getText(),
                sizeField.getText(),
                colorField.getText(),
                parse(costField.getText()),
                parse(sellField.getText()),
                parse(stockField.getText())
        );
        refreshTable();
    }

    @FXML
    private void onEditClick() {
        if (selected == null) return;
        Database.updateMerch(
                selected.getId(),
                nameField.getText(),
                typeField.getText(),
                sizeField.getText(),
                colorField.getText(),
                parse(costField.getText()),
                parse(sellField.getText()),
                parse(stockField.getText())
        );
        refreshTable();
    }

    @FXML
    private void onDeleteClick() {
        if (selected == null) return;
        Database.deleteMerch(selected.getId());
        refreshTable();
    }

    private int parse(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
}
