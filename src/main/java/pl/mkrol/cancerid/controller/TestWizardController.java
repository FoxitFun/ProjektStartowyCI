package pl.mkrol.cancerid.controller;

import javafx.fxml.FXML;
import pl.mkrol.cancerid.navigation.Navigator;
import pl.mkrol.cancerid.navigation.View;

/** Kreator testu: krok 1 (dane) i krok 2 (objawy). Na razie tylko przejścia między ekranami. */
public class TestWizardController {

    @FXML private void onCancel()       { Navigator.goTo(View.HOME); }
    @FXML private void onNext()         { Navigator.goTo(View.TEST_SYMPTOMS); }
    @FXML private void onBack()         { Navigator.goTo(View.TEST_PERSONAL); }
    @FXML private void onCalculate()    { Navigator.goTo(View.TEST_RESULT); }
}
