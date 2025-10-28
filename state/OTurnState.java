package state;
import model.Player;

public class OTurnState implements GameState {
    @Override
    public void next(GameContext context, Player lastMover, boolean hasWon, boolean isDraw) {
        if (hasWon) {
            context.setState(new OWonState()); // if O just moved and won, OWon
            return;
        }
        if (isDraw) {
            context.setState(new DrawState());
            return;
        }
        // Otherwise switch to X's turn
        context.setState(new XTurnState());
    }

    @Override
    public boolean isGameOver() {
        return false;
    }

    @Override
    public String label() {
        return "O_TURN";
    }
}
