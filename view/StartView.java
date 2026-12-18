package game.view;

import game.controller.GameController;
import game.engine.Role;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StartView {
    private Stage stage;
    private Button scarerBtn;
    private Button laugherBtn;
    private Button startBtn;
    private Label selectedLabel;
    private Role selectedRole = null;
    private GameController controller;
    private Button instructionsBtn;

    public StartView(Stage stage) {
        this.stage = stage;
        this.controller = new GameController(stage);
    }

    public void show() {
        Label title = new Label("DoorDasH");
        title.setStyle("-fx-font-size: 48px; -fx-font-weight: bold;");

        Label subtitle = new Label("Scare vs Laugh Touchdown");
        subtitle.setStyle("-fx-font-size: 20px;");

        Label chooseLabel = new Label("Choose Your Side:");
        chooseLabel.setStyle("-fx-font-size: 16px;");

        scarerBtn = new Button("SCARER");
        scarerBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");

        laugherBtn = new Button("LAUGHER");
        laugherBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");

        HBox sideBox = new HBox(20, scarerBtn, laugherBtn);
        sideBox.setAlignment(Pos.CENTER);

        selectedLabel = new Label("No side selected");
        selectedLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: gray;");

        startBtn = new Button("Start Game");
        startBtn.setStyle("-fx-font-size: 16px; -fx-padding: 12 30;");
        startBtn.setDisable(true);

        instructionsBtn = new Button("How to Play");
        instructionsBtn.setStyle("-fx-font-size: 13px; -fx-padding: 8 20;");

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.getChildren().addAll(
            title, subtitle,
            chooseLabel, sideBox,
            selectedLabel, startBtn,
            instructionsBtn
        );

        Scene scene = new Scene(root, 1200, 800);
        stage.setTitle("DoorDasH: Scare vs Laugh Touchdown");
        stage.setScene(scene);
        stage.show();
        setupEventHandlers();
    }

    private void setupEventHandlers() {
        scarerBtn.setOnAction(e -> {
            selectedRole = Role.SCARER;
            selectedLabel.setText("You selected: SCARER");
            selectedLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: green;");
            scarerBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20; -fx-border-color: green; -fx-border-width: 2;");
            laugherBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");
            startBtn.setDisable(false);
        });

        laugherBtn.setOnAction(e -> {
            selectedRole = Role.LAUGHER;
            selectedLabel.setText("You selected: LAUGHER");
            selectedLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: blue;");
            laugherBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20; -fx-border-color: blue; -fx-border-width: 2;");
            scarerBtn.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");
            startBtn.setDisable(false);
        });

        startBtn.setOnAction(e -> {
            controller.startGame(selectedRole);
        });

        instructionsBtn.setOnAction(e -> showInstructions());
    }

    private void showInstructions() {
        Stage popup = new Stage();
        popup.setTitle("How to Play");

        Label title = new Label("Game Instructions");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        String instructions =
            "GOAL: Be the first monster to reach cell 99 with 1000+ energy!\n\n" +
            "TURN ORDER:\n" +
            "1. Optionally use your Powerup (costs 500 energy)\n" +
            "2. Roll the dice to move forward\n" +
            "3. Land on a cell and trigger its effect\n\n" +
            "CELL TYPES:\n" +
            "- S-Door (pink): SCARER doors\n" +
            "- L-Door (purple): LAUGHER doors\n" +
            "- CARD (red): Draw a random card\n" +
            "- BELT (green): Move forward instantly\n" +
            "- SOCK (orange): Move backward, lose 100 energy\n" +
            "- MON (yellow): Trigger monster cell effect\n\n" +
            "MONSTER TYPES:\n" +
            "- Dasher: Moves 2x speed\n" +
            "- Dynamo: Double energy gains AND losses\n" +
            "- Multitasker: Half speed, +200 energy bonus\n" +
            "- Schemer: Steals energy from all monsters\n\n" +
            "WIN: Reach cell 99 with at least 1000 energy!";

        Label instructionLabel = new Label(instructions);
        instructionLabel.setStyle("-fx-font-size: 12px;");
        instructionLabel.setWrapText(true);

        Button closeBtn = new Button("Got it!");
        closeBtn.setOnAction(e -> popup.close());
        closeBtn.setStyle("-fx-font-size: 12px; -fx-padding: 8 20;");

        VBox layout = new VBox(15, title, instructionLabel, closeBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 25; -fx-background-color: #e3f2fd;");

        javafx.scene.control.ScrollPane scroll =
            new javafx.scene.control.ScrollPane(layout);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 500, 500);
        popup.setScene(scene);
        popup.initModality(javafx.stage.Modality.APPLICATION_MODAL);
        popup.showAndWait();
    }
}
