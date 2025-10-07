package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a greedy strategy. 
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSGreedy {
	
	/**
	 * Run main to play a Human (P1) against the computer P2. 
	 * The computer uses a greedy strategy, that is, it picks the first
	 * move which maximizes its number of token on the board.
	 * The output should be almost identical to that of OthelloControllerHumanVSHuman.
	 * @param args
	 */
    protected Othello othello;
    PlayerHuman player1;
    PlayerGreedy player2;

    public OthelloControllerHumanVSGreedy() {
        this.othello = new Othello();
        this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1);
        // Greedy player needs the board and which side it is playing
        this.player2 = new PlayerGreedy(this.othello.getBoard(), OthelloBoard.P2);
    }

    private void report() {
        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    private void reportFinal() {
        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2)
                + "  " + othello.getWinner() + " won\n";
        System.out.println(s);
    }

    public void play() {
        while (!othello.isGameOver()) {
            report();
            char turn = othello.getWhosTurn();

            if (turn == OthelloBoard.P1) {
                // keep asking until the human enters a legal move
                while (true) {
                    Move m = player1.getMove(); // just reads row/col
                    System.out.println(turn + " tries move " + m);
                    if (othello.move(m.getRow(), m.getCol())){
                        break;
                    }
                    System.out.println("Invalid move. Try one more.");
                }
            } else if (turn == OthelloBoard.P2) {
                Move m = player2.getMove(); // may be null if no legal moves
                if (m == null) {
                    System.out.println("O has no legal moves and passes.");
                    // Force turn recomputation without changing the board
                    // (getWhosTurn uses board.hasMove() so next loop gives X)
                } else {
                    System.out.println("O (Greedy) makes move " + m);
                    othello.move(m.getRow(), m.getCol()); // guaranteed legal by PlayerGreedy
                }
            }
        }
        reportFinal();
    }

	public static void main(String[] args) {
		OthelloControllerHumanVSGreedy oc = new OthelloControllerHumanVSGreedy();
        oc.play();
	}
}
