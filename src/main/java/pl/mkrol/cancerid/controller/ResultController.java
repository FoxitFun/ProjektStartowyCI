package pl.mkrol.cancerid.controller;

import javafx.fxml.FXML;
import pl.mkrol.cancerid.navigation.Navigator;
import pl.mkrol.cancerid.navigation.View;

/** Krok 3 testu: ranking Top 10 (dane przykładowe). */
public class ResultController {

    @FXML private void onNewTest()       { Navigator.goTo(View.TEST_PERSONAL); }
    @FXML private void onAboutDisease()  { Navigator.goTo(View.CANCERS); }
    @FXML private void onHospitals()     { Navigator.goTo(View.HOSPITALS); }
}
