package pl.mkrol.cancerid.navigation;

/** Wszystkie ekrany aplikacji: plik FXML + pozycja menu bocznego, która ma być podświetlona. */
public enum View {
    HOME("home.fxml", MenuItem.HOME),
    TEST_PERSONAL("test-personal.fxml", MenuItem.TEST),
    TEST_SYMPTOMS("test-symptoms.fxml", MenuItem.TEST),
    TEST_RESULT("test-result.fxml", MenuItem.TEST),
    CANCERS("cancers.fxml", MenuItem.CANCERS),
    HOSPITALS("hospitals.fxml", MenuItem.HOSPITALS),
    HISTORY("placeholder.fxml", MenuItem.HISTORY),
    SETTINGS("placeholder.fxml", MenuItem.SETTINGS);

    public enum MenuItem { HOME, TEST, CANCERS, HOSPITALS, HISTORY, SETTINGS }

    private final String fxml;
    private final MenuItem menuItem;

    View(String fxml, MenuItem menuItem) {
        this.fxml = fxml;
        this.menuItem = menuItem;
    }

    public String fxmlPath() {
        return "/fxml/" + fxml;
    }

    public MenuItem menuItem() {
        return menuItem;
    }
}
