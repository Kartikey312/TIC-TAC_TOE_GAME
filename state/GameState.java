// ...existing code...
package state;

import model.Player;

public interface GameState {
    void next(GameContext context, Player lastMover, boolean hasWon, boolean isDraw);
    boolean isGameOver();
    String label();
}
// ...existing code...