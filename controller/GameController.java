package game.controller;

import java.io.IOException;

import game.engine.Game;
import game.engine.Role;
import game.engine.cells.CardCell;
import game.engine.monsters.Monster;
import game.view.GameView;
import javafx.stage.Stage;

public class GameController {
    private Game game;
    private Stage stage;
    private GameView gameView;

    public GameController(Stage stage) {
        this.stage = stage;
    }

    public void startGame(Role selectedRole) {
        try {
            game = new Game(selectedRole);
            gameView = new GameView(stage, this);
            gameView.show();
        } catch (IOException e) {
            System.out.println("Error loading game data: " + e.getMessage());
        }
    }

    public Game getGame() {
        return game;
    }

    public void takeTurn(GameView view) {
        try {
            String currentName = game.getCurrent().getName();
            boolean wasFrozen = game.getCurrent().isFrozen();
            int posBefore = game.getCurrent().getPosition();
            int cardsBefore = game.getBoard().getCards().size();
            boolean isOnCardCell = isCurrentCellCardCell();

            game.engine.cards.Card topCard = null;
            if (isOnCardCell && !game.getBoard().getCards().isEmpty()) {
                topCard = game.getBoard().getCards().get(0);
            }

            game.playTurn();

            Monster justMoved = (game.getCurrent() == game.getPlayer()) ?
                game.getOpponent() : game.getPlayer();
            int posAfter = justMoved.getPosition();
            int steps = posAfter - posBefore;

            int cardsAfter = game.getBoard().getCards().size();
            boolean cardWasDrawn = isOnCardCell && (cardsAfter != cardsBefore);

            if (wasFrozen) {
                view.setActionLog(currentName + " was FROZEN - turn skipped!");
            } else {
                view.setActionLog(currentName + " moved from cell "
                    + posBefore + " to cell " + posAfter
                    + "  (+" + steps + " steps)");
            }

            if (cardWasDrawn && topCard != null) {
                view.showCardNotification(topCard.getName(), topCard.getDescription());
            }

            view.refreshPanels();

            Monster winner = game.getWinner();
            if (winner != null) {
                view.showWinner(winner);
            }

        } catch (Exception e) {
            view.showError("Cannot perform action: " + e.getMessage());
        }
    }

    private boolean isCurrentCellCardCell() {
        int pos = game.getCurrent().getPosition();
        int row = pos / 10;
        int col = pos % 10;
        if (row % 2 == 1) col = 9 - col;
        return game.getBoard().getBoardCells()[row][col]
               instanceof CardCell;
    }
}
