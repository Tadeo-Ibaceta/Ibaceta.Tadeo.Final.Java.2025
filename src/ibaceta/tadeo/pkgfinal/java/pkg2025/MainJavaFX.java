package ibaceta.tadeo.pkgfinal.java.pkg2025;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainJavaFX extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/ibaceta/tadeo/pkgfinal/java/pkg2025/vista/Principal.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Gestor de Vehículos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}