package pl.mkrol.cancerid.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import pl.mkrol.cancerid.controller.MainController;

import java.io.IOException;
import java.io.UncheckedIOException;

/** Podmienia środek głównego BorderPane – menu boczne zostaje na miejscu. */
public final class Navigator {

    private static MainController main;

    private Navigator() {
    }

    public static void init(MainController mainController) {
        main = mainController;
    }

    public static void goTo(View view) {
        try {
            Parent content = FXMLLoader.load(Navigator.class.getResource(view.fxmlPath()));
            main.show(view, content);
        } catch (IOException e) {
            throw new UncheckedIOException("Nie udało się wczytać " + view.fxmlPath(), e);
        }
    }
}
