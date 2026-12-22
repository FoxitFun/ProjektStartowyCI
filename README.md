# Cancer Indyfikator

Aplikacja desktopowa (JavaFX + FXML). Plan projektu i makiety: `docs/Cancer Indyfikator - plan i wizualizacje.pdf`.

**Etap obecny:** makieta wizualna – wszystkie ekrany z planu są zbudowane w FXML i można się między nimi
przełączać (menu boczne, kafelki, przyciski kreatora), ale bez logiki i bez bazy danych. Dane na ekranach są przykładowe.

## Uruchomienie

- IntelliJ IDEA: *File → Open* → folder z `pom.xml`, Project SDK = **JDK 27**.
- Maven → Plugins → javafx → `javafx:run` albo w terminalu: `mvn clean javafx:run`.

## Struktura

```
src/main/java/pl/mkrol/cancerid/
├─ App.java / Launcher.java        start JavaFX
├─ navigation/Navigator.java       podmienia środek głównego BorderPane
├─ navigation/View.java            lista ekranów (plik FXML + pozycja menu)
└─ controller/                     kontrolery widoków (na razie tylko nawigacja)
src/main/resources/
├─ fxml/   main, home, test-personal, test-symptoms, test-result, cancers, hospitals, placeholder
└─ css/theme.css                   paleta kolorów i style komponentów
```

Nowy ekran = plik w `fxml/` + wpis w enumie `View` + `Navigator.goTo(View.X)` w kontrolerze.
# ProjektStartowyCI
