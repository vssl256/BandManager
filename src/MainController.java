import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import java.io.IOException;

public class MainController {

    @FXML
    private StackPane contentArea;

    @FXML
    private void showTracks() {
        loadView( "view/Tracks.fxml" );
    }

    @FXML
    private void showConcerts() {
        loadView( "view/Concerts.fxml" );
    }

    @FXML
    private void showMerch() {
        loadView( "view/Merchandise.fxml" );
    }

    @FXML
    private void showMerchSales() { loadView( "view/MerchSales.fxml" ); }

    @FXML
    private void showSetlists() {
        loadView("view/Setlists.fxml");
    }

    private void loadView(String fxmlFile) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxmlFile));
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            System.err.println("Error loading app.view: " + e.getMessage());
        }
    }
}