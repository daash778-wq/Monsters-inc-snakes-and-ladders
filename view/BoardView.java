package game.view;

import game.engine.Board;
import game.engine.cells.*;
import game.engine.monsters.Monster;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class BoardView {
    private GridPane grid;
    private StackPane[][] cellPanes;

    public BoardView() {
        this.cellPanes = new StackPane[10][10];
        this.grid = new GridPane();
        this.grid.setHgap(2);
        this.grid.setVgap(2);
    }

    public GridPane buildBoard(Board board) {
        Cell[][] cells = board.getBoardCells();

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Cell cell = cells[row][col];
                StackPane cellPane = createCellPane(cell, row, col);
                cellPanes[row][col] = cellPane;

                int gridRow = 9 - row;
                grid.add(cellPane, col, gridRow);
            }
        }
        return grid;
    }

    private StackPane createCellPane(Cell cell, int row, int col) {
        StackPane pane = new StackPane();
        pane.setPrefSize(70, 70);

        String color = getCellColor(cell);
        pane.setStyle("-fx-background-color: " + color +
                      "; -fx-border-color: #999; -fx-border-width: 1;");

        int index = getIndexFromRowCol(row, col);
        Label indexLabel = new Label(String.valueOf(index));
        indexLabel.setStyle("-fx-font-size: 9px; -fx-text-fill: #333;");
        StackPane.setAlignment(indexLabel, Pos.TOP_LEFT);
        indexLabel.setTranslateX(3);
        indexLabel.setTranslateY(2);

        Label typeLabel = new Label(getCellSymbol(cell));
        typeLabel.setStyle("-fx-font-size: 10px; -fx-font-weight: bold;");

        Label energyLabel = new Label("");
        if (cell instanceof DoorCell) {
            DoorCell door = (DoorCell) cell;
            energyLabel.setText("E:" + door.getEnergy());
            energyLabel.setStyle("-fx-font-size: 9px; -fx-text-fill: #444;");
        }
        StackPane.setAlignment(energyLabel, Pos.BOTTOM_CENTER);
        energyLabel.setTranslateY(-2);

        pane.getChildren().addAll(typeLabel, indexLabel, energyLabel);
        return pane;
    }

    private String getCellColor(Cell cell) {
        if (cell == null) return "#fffde7";
        if (cell instanceof DoorCell) {
            DoorCell door = (DoorCell) cell;
            if (door.isActivated()) return "#bdbdbd";
            return door.getRole() == game.engine.Role.SCARER ? "#ffcccc" : "#ccccff";
        }
        if (cell instanceof MonsterCell)       return "#ffe0b2";
        if (cell instanceof CardCell)          return "#ffcdd2";
        if (cell instanceof ConveyorBelt)      return "#c8e6c9";
        if (cell instanceof ContaminationSock) return "#ffe0b2";
        return "#fffde7";
    }

    private String getCellSymbol(Cell cell) {
        if (cell == null)                       return "";
        if (cell instanceof DoorCell) {
            DoorCell door = (DoorCell) cell;
            return door.getRole() == game.engine.Role.SCARER ? "S-Door" : "L-Door";
        }
        if (cell instanceof MonsterCell)        return "MON";
        if (cell instanceof CardCell)           return "CARD";
        if (cell instanceof ConveyorBelt)       return "BELT";
        if (cell instanceof ContaminationSock)  return "SOCK";
        return "";
    }

    private int getIndexFromRowCol(int row, int col) {
        if (row % 2 == 0) {
            return row * 10 + col;
        } else {
            return row * 10 + (9 - col);
        }
    }

    public StackPane getCellPane(int row, int col) {
        return cellPanes[row][col];
    }

    public void updateMonsterPositions(Monster player, Monster opponent) {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                StackPane pane = cellPanes[row][col];
                pane.getChildren().removeIf(node ->
                    "monster".equals(node.getUserData()));
            }
        }
        placeMonsterOnCell(player, true);
        placeMonsterOnCell(opponent, false);
    }

    private void placeMonsterOnCell(Monster monster, boolean isPlayer) {
        int[] rc = getRowColFromIndex(monster.getPosition());
        StackPane pane = cellPanes[rc[0]][rc[1]];

        Label monsterLabel = new Label(isPlayer ? "[P]" : "[O]");
        monsterLabel.setStyle(
            "-fx-font-size: 10px; -fx-font-weight: bold;" +
            "-fx-text-fill: " + (isPlayer ? "#0d47a1" : "#880e4f") + ";"
        );
        monsterLabel.setUserData("monster");
        StackPane.setAlignment(monsterLabel, Pos.BOTTOM_RIGHT);
        monsterLabel.setTranslateX(-3);
        monsterLabel.setTranslateY(-3);

        pane.getChildren().add(monsterLabel);
    }

    private int[] getRowColFromIndex(int index) {
        int row = index / 10;
        int col = index % 10;
        if (row % 2 == 1)
            col = 9 - col;
        return new int[]{row, col};
    }

    public void refreshCellColors(game.engine.Board board) {
        game.engine.cells.Cell[][] cells = board.getBoardCells();
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                game.engine.cells.Cell cell = cells[row][col];
                if (cell instanceof game.engine.cells.DoorCell) {
                    String color = getCellColor(cell);
                    cellPanes[row][col].setStyle(
                        "-fx-background-color: " + color +
                        "; -fx-border-color: #999; -fx-border-width: 1;"
                    );
                }
            }
        }
    }
}
