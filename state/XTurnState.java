package state;
import model.Player;

public class XTurnState implements GameState {
    @Override
    public void next(GameContext context, Player lastMover, boolean hasWon, boolean isDraw) {
        if (hasWon) {
            context.setState(new XWonState()); // if X just moved and won, XWon
            return;
        }
        if (isDraw) {
            context.setState(new DrawState());
            return;
        }
        // Otherwise switch to O's turn
        context.setState(new OTurnState());
    }

    @Override
    public boolean isGameOver() {
        return false;
    }

    @Override
    public String label() {
        return "X_TURN";
    }
}
