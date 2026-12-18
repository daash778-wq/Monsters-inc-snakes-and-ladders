package game.view;

import game.engine.monsters.Dasher;
import game.engine.monsters.Dynamo;
import game.engine.monsters.Monster;
import game.engine.monsters.MultiTasker;
import game.engine.monsters.Schemer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;

public class MonsterPanel extends VBox {

    private Label nameLabel;
    private Label typeLabel;
    private Label originalRoleLabel;
    private Label currentRoleLabel;
    private Label energyLabel;
    private Label positionLabel;
    private Label statusLabel;
    private boolean isPlayer;

    public MonsterPanel(boolean isPlayer) {
        this.isPlayer = isPlayer;

        this.setSpacing(8);
        this.setPadding(new Insets(12));
        this.setPrefWidth(180);
        this.setAlignment(Pos.TOP_CENTER);

        String panelColor = isPlayer ? "#e3f2fd" : "#fce4ec";
        String borderColor = isPlayer ? "#1565c0" : "#880e4f";
        this.setStyle(
            "-fx-background-color: " + panelColor + ";" +
            "-fx-border-color: " + borderColor + ";" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );

        Label header = new Label(isPlayer ? "YOU" : "OPPONENT");
        header.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        nameLabel = new Label("Name: -");
        nameLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        typeLabel = new Label("Type: -");
        typeLabel.setStyle("-fx-font-size: 11px;");

        originalRoleLabel = new Label("Role: -");
        originalRoleLabel.setStyle("-fx-font-size: 11px;");

        currentRoleLabel = new Label("Current Role: -");
        currentRoleLabel.setStyle("-fx-font-size: 11px;");

        energyLabel = new Label("Energy: -");
        energyLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        positionLabel = new Label("Position: -");
        positionLabel.setStyle("-fx-font-size: 11px;");

        statusLabel = new Label("");
        statusLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #b71c1c;");
        statusLabel.setWrapText(true);

        this.getChildren().addAll(
            header,
            makeSeparator(),
            nameLabel,
            typeLabel,
            originalRoleLabel,
            currentRoleLabel,
            makeSeparator(),
            energyLabel,
            positionLabel,
            makeSeparator(),
            statusLabel
        );
    }

    public void update(Monster monster) {
        nameLabel.setText("Name: " + monster.getName());
        typeLabel.setText("Type: " + getMonsterType(monster));
        originalRoleLabel.setText("Original: " + monster.getOriginalRole());

        if (monster.isConfused()) {
            currentRoleLabel.setText("Current: " + monster.getRole() + " (Confused)");
            currentRoleLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #e65100;");
        } else {
            currentRoleLabel.setText("Current: " + monster.getRole());
            currentRoleLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: black;");
        }

        energyLabel.setText("Energy: " + monster.getEnergy());
        positionLabel.setText("Position: " + monster.getPosition());

        StringBuilder status = new StringBuilder();
        if (monster.isFrozen())   status.append("FROZEN\n");
        if (monster.isShielded()) status.append("SHIELDED\n");
        if (monster.isConfused()) status.append("CONFUSED ("
                                      + monster.getConfusionTurns() + " turns)\n");
        statusLabel.setText(status.toString().trim());
    }

    private String getMonsterType(Monster monster) {
        if (monster instanceof Dasher)      return "Dasher";
        if (monster instanceof Dynamo)      return "Dynamo";
        if (monster instanceof MultiTasker) return "Multitasker";
        if (monster instanceof Schemer)     return "Schemer";
        return "Unknown";
    }

    private Separator makeSeparator() {
        Separator sep = new Separator();
        sep.setStyle("-fx-opacity: 0.4;");
        return sep;
    }
}
