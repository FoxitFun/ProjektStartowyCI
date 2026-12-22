package pl.mkrol.cancerid.controller;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import pl.mkrol.cancerid.navigation.Navigator;
import pl.mkrol.cancerid.navigation.View;

import java.util.EnumMap;
import java.util.Map;

/** Główne okno: menu boczne (zawsze widoczne) + wymienny obszar treści. */
public class MainController {

    @FXML private BorderPane root;
    @FXML private Button navHome;
    @FXML private Button navTest;
    @FXML private Button navCancers;
    @FXML private Button navHospitals;
    @FXML private Button navHistory;
    @FXML private Button navSettings;

    private final Map<View.MenuItem, Button> menu = new EnumMap<>(View.MenuItem.class);

    @FXML
    private void initialize() {
        menu.put(View.MenuItem.HOME, navHome);
        menu.put(View.MenuItem.TEST, navTest);
        menu.put(View.MenuItem.CANCERS, navCancers);
        menu.put(View.MenuItem.HOSPITALS, navHospitals);
        menu.put(View.MenuItem.HISTORY, navHistory);
        menu.put(View.MenuItem.SETTINGS, navSettings);

        Navigator.init(this);
        Navigator.goTo(View.HOME);
    }

    /** Wywoływane przez Navigator: wstawia widok i podświetla pozycję menu. */
    public void show(View view, Parent content) {
        root.setCenter(content);
        menu.values().forEach(b -> b.getStyleClass().remove("active"));
        menu.get(view.menuItem()).getStyleClass().add("active");
    }

    @FXML private void onHome()      { Navigator.goTo(View.HOME); }
    @FXML private void onTest()      { Navigator.goTo(View.TEST_PERSONAL); }
    @FXML private void onCancers()   { Navigator.goTo(View.CANCERS); }
    @FXML private void onHospitals() { Navigator.goTo(View.HOSPITALS); }
    @FXML private void onHistory()   { Navigator.goTo(View.HISTORY); }
    @FXML private void onSettings()  { Navigator.goTo(View.SETTINGS); }
}
