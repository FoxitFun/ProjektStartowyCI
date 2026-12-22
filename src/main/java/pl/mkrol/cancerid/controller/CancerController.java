package pl.mkrol.cancerid.controller;

import javafx.fxml.FXML;
import pl.mkrol.cancerid.navigation.Navigator;
import pl.mkrol.cancerid.navigation.View;

/** Przeglądarka chorób (lista + szczegóły). */
public class CancerController {

    @FXML private void onWhereToTreat() { Navigator.goTo(View.HOSPITALS); }
}
