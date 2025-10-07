package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a random strategy. 
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSRandom {
    protected Othello othello;
    PlayerHuman player1;
    PlayerRandom player2;

    /**
	 * Run main to play a Human (P1) against the computer P2. 
	 * The computer uses a random strategy, that is, it randomly picks 
	 * one of its possible moves.
	 * The output should be almost identical to that of OthelloControllerHumanVSHuman.

	 * @param args
	 */
    public OthelloControllerHumanVSRandom() {
        this.othello = new Othello();
        this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1);
        this.player2 = new PlayerRandom(this.othello.getBoard(), OthelloBoard.P2);
    }

    public void play() {
        while (!othello.isGameOver()) {
            report();
            char turn = othello.getWhosTurn();

            if (turn == OthelloBoard.P1) {
                // keep asking until human enters a legal move
                while (true) {
                    Move m = player1.getMove();
                    System.out.println(turn + " tries move " + m);
                    if (othello.move(m.getRow(), m.getCol())) break;
                    System.out.println("Invalid move. Try again.");
                }
            } else { // P2 Random
                Move m = player2.getMove(); // may be null if no legal moves
                if (m == null) {
                    System.out.println("O has no legal moves and passes.");
                } else {
                    System.out.println("O (Random) makes move " + m);
                    othello.move(m.getRow(), m.getCol());
                }
            }
        }
        reportFinal();
    }

    private void report() {
        String s = othello.getBoardString()
                + OthelloBoard.P1 + ":" + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    private void reportFinal() {
        String s = othello.getBoardString()
                + OthelloBoard.P1 + ":" + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWinner() + " won\n";
        System.out.println(s);
    }
	public static void main(String[] args) {
		
		OthelloControllerHumanVSRandom oc = new OthelloControllerHumanVSRandom();
		oc.play();
	}
}
