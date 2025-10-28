package state;
import model.Player;

public class OWonState implements GameState {
    @Override
    public void next(GameContext context, Player lastMover, boolean hasWon, boolean isDraw) {
        // terminal state
    }

    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public String label() {
        return "O_WON";
    }
}
