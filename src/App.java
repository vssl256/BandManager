import controllers.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) {
        launch( args );
    };
    @Override
    public void start( Stage primaryStage ) throws Exception {
        Database.init();
        FXMLLoader loader = new FXMLLoader( getClass().getResource( "view/Main.fxml" ) );
        Scene scene = new Scene( loader.load() );
        primaryStage.setScene( scene );
        primaryStage.setTitle( "Band Manager" );
        primaryStage.show();
    }
}