package game.view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.stage.Stage;
import game.controller.GameController;
import game.engine.monsters.Monster;
import javafx.stage.Modality;

public class GameView {
    private Stage stage;
    private GameController controller;
    private MonsterPanel playerPanel;
    private MonsterPanel opponentPanel;
    private Label turnLabel;
    private Label actionLog;
    private Button powerupBtn;
    private Button rollBtn;
    private BoardView boardView;

    public GameView(Stage stage, GameController controller) {
        this.stage = stage;
        this.controller = controller;
    }

    public void show() {
        playerPanel = new MonsterPanel(true);
        playerPanel.update(controller.getGame().getPlayer());

        opponentPanel = new MonsterPanel(false);
        opponentPanel.update(controller.getGame().getOpponent());

        boardView = new BoardView();
        GridPane boardGrid = boardView.buildBoard(controller.getGame().getBoard());

        HBox centerRow = new HBox(10, playerPanel, boardGrid, opponentPanel);
        centerRow.setAlignment(Pos.CENTER);

        VBox bottomBar = buildControlBar();

        VBox root = new VBox(10, centerRow, bottomBar);
        root.setStyle("-fx-padding: 10; -fx-background-color: #fafafa;");

        Scene scene = new Scene(root, 1200, 850);
        stage.setScene(scene);
        stage.show();

        setupControls();
        boardView.updateMonsterPositions(
            controller.getGame().getPlayer(),
            controller.getGame().getOpponent()
        );
        setupCheatKeys(scene);

    }

    private VBox buildControlBar() {
        turnLabel = new Label("Current Turn: " +
            controller.getGame().getCurrent().getName());
        turnLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        actionLog = new Label("Roll the dice to begin!");
        actionLog.setStyle("-fx-font-size: 12px; -fx-text-fill: #555;");
        actionLog.setWrapText(true);

        powerupBtn = new Button("Use Powerup (costs 500)");
        powerupBtn.setStyle("-fx-font-size: 12px; -fx-padding: 8 16;");

        rollBtn = new Button("Roll Dice");
        rollBtn.setStyle(
            "-fx-font-size: 14px; -fx-font-weight: bold;" +
            "-fx-padding: 10 24; -fx-background-color: #1565c0;" +
            "-fx-text-fill: white; -fx-background-radius: 6;"
        );

        HBox buttons = new HBox(15, powerupBtn, rollBtn);
        buttons.setAlignment(Pos.CENTER);

        VBox bar = new VBox(8, turnLabel, buttons, actionLog);
        bar.setAlignment(Pos.CENTER);
        bar.setStyle(
            "-fx-background-color: #eceff1;" +
            "-fx-border-color: #90a4ae;" +
            "-fx-border-width: 1 0 0 0;" +
            "-fx-padding: 12;"
        );
        return bar;
    }

    private void setupControls() {
        powerupBtn.setOnAction(e -> {
            try {
                controller.getGame().usePowerup();
                actionLog.setText(controller.getGame().getCurrent().getName()
                    + " used their powerup!");
                refreshPanels();
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        rollBtn.setOnAction(e -> {
            controller.takeTurn(this);
        });
    }

    public void refreshPanels() {
        playerPanel.update(controller.getGame().getPlayer());
        opponentPanel.update(controller.getGame().getOpponent());

        Monster current = controller.getGame().getCurrent();
        if (current.isFrozen()) {
            turnLabel.setText("Current Turn: " + current.getName()
                + " (FROZEN - will skip!)");
            turnLabel.setStyle(
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1565c0;");
        } else {
            turnLabel.setText("Current Turn: " + current.getName());
            turnLabel.setStyle(
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: black;");
        }

        boardView.updateMonsterPositions(
            controller.getGame().getPlayer(),
            controller.getGame().getOpponent()
        );
        boardView.refreshCellColors(controller.getGame().getBoard());
    }

    public void setActionLog(String message) {
        actionLog.setText(message);
    }

    public void showWinner(Monster winner) {
        Monster loser = (winner == controller.getGame().getPlayer()) ?
            controller.getGame().getOpponent() :
            controller.getGame().getPlayer();

        WinView winView = new WinView(stage, winner, loser);
        winView.show();
    }

    public void showCardNotification(String cardName, String cardEffect) {
        Stage popup = new Stage();
        popup.setTitle("Card Drawn!");

        Label nameLabel = new Label("Card: " + cardName);
        nameLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Label effectLabel = new Label("Effect: " + cardEffect);
        effectLabel.setStyle("-fx-font-size: 12px;");
        effectLabel.setWrapText(true);

        Button closeBtn = new Button("OK");
        closeBtn.setOnAction(e -> popup.close());
        closeBtn.setStyle("-fx-font-size: 12px; -fx-padding: 8 20;");

        VBox layout = new VBox(15, nameLabel, effectLabel, closeBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20; -fx-background-color: #fff9c4;");

        Scene popupScene = new Scene(layout, 350, 200);
        popup.setScene(popupScene);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.showAndWait();
    }

    public void showError(String message) {
        Stage popup = new Stage();
        popup.setTitle("Invalid Action!");

        Label msgLabel = new Label(message);
        msgLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #b71c1c;");
        msgLabel.setWrapText(true);

        Button closeBtn = new Button("OK");
        closeBtn.setOnAction(e -> popup.close());
        closeBtn.setStyle("-fx-font-size: 12px; -fx-padding: 8 20;");

        VBox layout = new VBox(15, msgLabel, closeBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20; -fx-background-color: #ffebee;");

        Scene scene = new Scene(layout, 350, 160);
        popup.setScene(scene);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.showAndWait();
    }
    private void setupCheatKeys(Scene scene) {
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W:
                    controller.getGame().getPlayer().setPosition(99);
                    refreshPanels();
                    actionLog.setText("CHEAT: Player moved to cell 99!");
                    break;
                case E:
                    controller.getGame().getPlayer().alterEnergy(500);
                    refreshPanels();
                    actionLog.setText("CHEAT: Player energy increased by 500!");
                    break;
                default:
                    break;
            }
        });
    }
}
