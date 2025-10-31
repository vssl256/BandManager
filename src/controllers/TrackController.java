package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Track;

public class TrackController {

    @FXML private TableView<Track> table;
    @FXML private TableColumn<Track, Integer> idColumn;
    @FXML private TableColumn<Track, String> titleColumn;
    @FXML private TableColumn<Track, String> albumColumn;

    @FXML private TextField titleField;
    @FXML private TextField albumField;

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory( new PropertyValueFactory<>( "id" ) );
        titleColumn.setCellValueFactory( new PropertyValueFactory<>( "title" ) );
        albumColumn.setCellValueFactory( new PropertyValueFactory<>( "album" ) );

        refreshTable();
        table.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> onRowSelected(newValue)
        );
    }

    @FXML
    private void onRowSelected(Track track) {
        titleField.setText( track.getTitle() );
        albumField.setText( track.getAlbum() );
    }

    @FXML
    public void trackAdd() {
        String title = titleField.getText();
        String album = albumField.getText();

        if (title.isEmpty()) return;

        Database.addTrack(title, album);
        titleField.clear();
        albumField.clear();
        refreshTable();
    }
    @FXML
    public void trackEdit() {
        Track selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        String newTitle = titleField.getText();
        String newAlbum = albumField.getText();

        if (newTitle.isEmpty()) return;

        Database.updateTrack(selected.getId(), newTitle, newAlbum);
        refreshTable();
    }
    @FXML
    public void trackRemove() {
        Track selected = table.getSelectionModel().getSelectedItem();

        Database.deleteTrack(selected.getId());
        refreshTable();
    }

    public void refreshTable() {
        table.setItems( Database.getTracks() );
    }
}
