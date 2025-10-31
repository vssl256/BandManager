package controllers;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import models.Setlist;

import java.sql.SQLException;

public class SetlistController {
    @FXML private TableView<Setlist> table;
    @FXML private TableColumn<Setlist, String> concertColumn;
    @FXML private TableColumn<Setlist, String> trackColumn;
    @FXML private TableColumn<Setlist, Integer> orderColumn;

    @FXML private TextField concertIdField;
    @FXML private TextField trackIdField;
    @FXML private TextField orderField;

    private Database.SetlistsDAO dao;

    @FXML
    public void initialize() throws SQLException {
        dao = new Database.SetlistsDAO(Database.getConnection());

        concertColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getConcertName()));
        trackColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTrackName()));
        orderColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getOrderNumber()).asObject());

        loadData();

        table.setOnMouseClicked(this::onRowSelected);
    }

    private void loadData() {
        ObservableList<Setlist> list = dao.getAll();
        table.setItems(list);
    }

    private void onRowSelected( MouseEvent e) {
        Setlist selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            concertIdField.setText(String.valueOf(selected.getConcertId()));
            trackIdField.setText(String.valueOf(selected.getTrackId()));
            orderField.setText(String.valueOf(selected.getOrderNumber()));
        }
    }

    @FXML
    private void onAddClick() {
        try {
            int concertId = Integer.parseInt(concertIdField.getText());
            int trackId = Integer.parseInt(trackIdField.getText());
            int order = Integer.parseInt(orderField.getText());
            dao.add(new Setlist(concertId, "", trackId, "", order));
            loadData();
        } catch (Exception ex) {
            showAlert("Ошибка", "Проверьте введённые данные!");
        }
    }

    @FXML
    private void onEditClick() {
        Setlist selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                int order = Integer.parseInt(orderField.getText());
                selected.setOrderNumber(order);
                dao.update(selected);
                loadData();
            } catch (Exception ex) {
                showAlert("Ошибка", "Проверьте введённые данные!");
            }
        }
    }

    @FXML
    private void onDeleteClick() {
        Setlist selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dao.delete(selected);
            loadData();
        }
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setTitle(title);
        a.showAndWait();
    }
}
