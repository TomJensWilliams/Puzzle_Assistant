package io.github.tomjenswilliams.puzzleassistant.shared.navigation;

public enum Screen {

    HOME("/io/github/tomjenswilliams/puzzleassistant/home/view/home-view.fxml");

    private final String fxmlPath;

    Screen(String fxmlPath) {
        this.fxmlPath = fxmlPath;
    }

    public String getFxmlPath() {
        return fxmlPath;
    }
}