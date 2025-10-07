package ca.utoronto.utm.assignment1.othello;

import java.util.ArrayList;
import java.util.Random;

/**
 * PlayerRandom makes a move by first determining all possible moves that this
 * player can make, putting them in an ArrayList, and then randomly choosing one
 * of them.
 * 
 * @author arnold
 *
 */
public class PlayerRandom {
	private final OthelloBoard board;
    private final char player;
	private Random rand = new Random();
    public PlayerRandom(OthelloBoard board, char player) {
        this.board = board;
        this.player = player;
    }
    public Move getMove() {
        int dim = board.getDimension();
        ArrayList<Move> legal = new ArrayList<>();

        for (int r = 0; r < dim; r++) {
            for (int c = 0; c < dim; c++) {
                if (flipsIfMove(r, c, player) > 0) {
                    legal.add(new Move(r, c));
                }
            }
        }
        if (legal.isEmpty()) {
            return null;
        }
        return legal.get(rand.nextInt(legal.size()));
    }
    private int flipsIfMove(int row, int col, char p) {
        if (board.get(row, col) != OthelloBoard.EMPTY){
            return 0;
        }

        char opp = OthelloBoard.otherPlayer(p);
        int total = 0;

        for (int drow = -1; drow <= 1; drow++) {
            for (int dcol = -1; dcol <= 1; dcol++) {
                if (drow == 0 && dcol == 0) continue;

                int nr = row + drow, nc = col + dcol;
                if (board.get(nr, nc) != opp) continue; // must start with opponent

                int count = 0;
                while (board.get(nr, nc) == opp) {
                    nr += drow; nc += dcol; count++;
                }
                if (board.get(nr, nc) == p) total += count; // capped by our piece
            }
        }
        return total;
    }
}
