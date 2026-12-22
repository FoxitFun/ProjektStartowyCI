module pl.mkrol.cancerid {
    requires javafx.controls;
    requires javafx.fxml;

    opens pl.mkrol.cancerid.controller to javafx.fxml;

    exports pl.mkrol.cancerid;
    exports pl.mkrol.cancerid.controller;
    exports pl.mkrol.cancerid.navigation;
}
