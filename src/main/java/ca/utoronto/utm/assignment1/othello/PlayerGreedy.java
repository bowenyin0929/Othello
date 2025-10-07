package ca.utoronto.utm.assignment1.othello;

/**
 * PlayerGreedy makes a move by considering all possible moves that the player
 * can make. Each move leaves the player with a total number of tokens.
 * getMove() returns the first move which maximizes the number of
 * tokens owned by this player. In case of a tie, between two moves,
 * (row1,column1) and (row2,column2) the one with the smallest row wins. In case
 * both moves have the same row, then the smaller column wins.
 * 
 * Example: Say moves (2,7) and (3,1) result in the maximum number of tokens for
 * this player. Then (2,7) is returned since 2 is the smaller row.
 * 
 * Example: Say moves (2,7) and (2,4) result in the maximum number of tokens for
 * this player. Then (2,4) is returned, since the rows are tied, but (2,4) has
 * the smaller column.
 * 
 * See the examples supplied in the assignment handout.
 * 
 * @author arnold
 *
 */
public class PlayerGreedy {
    private final OthelloBoard board;
    private final char player;

    public PlayerGreedy(OthelloBoard board, char player) {
        this.board = board;
        this.player = player;
    }
	public Move getMove() {

        int dim = board.getDimension();
        int bestFlips = -1;   // -1 means "no legal move yet"
        int bestRow = -1;
        int bestCol = -1;

        for (int r = 0; r < dim; r++) {
            for (int c = 0; c < dim; c++) {
                int flips = flipsIfMove(r, c, player);
                if (flips > bestFlips) {
                    bestFlips = flips;
                    bestRow = r;
                    bestCol = c;
                } else if (flips == bestFlips && flips > 0) {
                    // tie-breaker: smaller row, then smaller column
                    if (r < bestRow || (r == bestRow && c < bestCol)) {
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        if (bestFlips <= 0) {
            return null; // no legal moves for this player
        }
        return new Move(bestRow, bestCol);
	}
    private int flipsIfMove(int row, int col, char player) {
        if (board.get(row, col) != OthelloBoard.EMPTY) {
            return 0; // already occupied
        }
        if (player != OthelloBoard.P1 && player != OthelloBoard.P2) {
            return 0;
        }

        int total = 0;
        char opp = OthelloBoard.otherPlayer(player);

        for (int drow = -1; drow <= 1; drow++) {
            for (int dcol = -1; dcol <= 1; dcol++) {
                if (drow == 0 && dcol == 0) continue;

                int nr = row + drow;
                int nc = col + dcol;

                // First neighbor must be opponent to start a capture line
                if (board.get(nr, nc) != opp) continue;

                int count = 0;
                // Walk through opponent run
                while (board.get(nr, nc) == opp) {
                    nr += drow;
                    nc += dcol;
                    count += 1;
                }

                // Legal only if the run is capped by our own piece
                if (board.get(nr, nc) == player) {
                    total += count;
                }
            }
        }
        return total; // 0 means not a legal move
    }
}
