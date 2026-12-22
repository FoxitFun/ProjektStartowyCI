package pl.mkrol.cancerid.controller;

import javafx.fxml.FXML;
import pl.mkrol.cancerid.navigation.Navigator;
import pl.mkrol.cancerid.navigation.View;

/** Ekran główny z trzema kafelkami. */
public class HomeController {

    @FXML private void onOpenTest()       { Navigator.goTo(View.TEST_PERSONAL); }
    @FXML private void onOpenCancers()    { Navigator.goTo(View.CANCERS); }
    @FXML private void onOpenHospitals()  { Navigator.goTo(View.HOSPITALS); }
    @FXML private void onShowLastResult() { Navigator.goTo(View.TEST_RESULT); }
}
