package game.view;

import game.engine.monsters.Monster;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WinView {
    private Stage stage;
    private Monster winner;
    private Monster loser;

    public WinView(Stage stage, Monster winner, Monster loser) {
        this.stage = stage;
        this.winner = winner;
        this.loser = loser;
    }

    public void show() {
        Label gameOverLabel = new Label("GAME OVER!");
        gameOverLabel.setStyle(
            "-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: #b71c1c;");

        Label winnerLabel = new Label("Winner: " + winner.getName());
        winnerLabel.setStyle(
            "-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1b5e20;");

        Label winnerRole = new Label("Role: " + winner.getOriginalRole());
        winnerRole.setStyle("-fx-font-size: 18px;");

        Label winnerEnergy = new Label(
            winner.getName() + "  final energy: " + winner.getEnergy());
        winnerEnergy.setStyle(
            "-fx-font-size: 16px; -fx-text-fill: #1b5e20; -fx-font-weight: bold;");

        Label loserEnergy = new Label(
            loser.getName() + " final energy: " + loser.getEnergy());
        loserEnergy.setStyle("-fx-font-size: 16px; -fx-text-fill: #b71c1c;");

        Button returnBtn = new Button("Return to Start");
        returnBtn.setStyle(
            "-fx-font-size: 14px; -fx-padding: 12 30;" +
            "-fx-background-color: #1565c0; -fx-text-fill: white;" +
            "-fx-background-radius: 6;");
        returnBtn.setOnAction(e -> {
            StartView startView = new StartView(stage);
            startView.show();
        });

        VBox root = new VBox(20,
            gameOverLabel,
            winnerLabel,
            winnerRole,
            new Separator(),
            winnerEnergy,
            loserEnergy,
            new Separator(),
            returnBtn
        );
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(60));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Scene scene = new Scene(root, 1200, 800);
        stage.setScene(scene);
        stage.show();
    }
}