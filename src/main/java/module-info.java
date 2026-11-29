
module io.github.tomjenswilliams.puzzleassistant {
    requires javafx.controls;
    requires javafx.fxml;

    exports io.github.tomjenswilliams.puzzleassistant to javafx.graphics;
    opens io.github.tomjenswilliams.puzzleassistant.home.controller to javafx.fxml;
}