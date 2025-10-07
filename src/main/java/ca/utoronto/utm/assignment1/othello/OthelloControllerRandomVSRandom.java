package ca.utoronto.utm.assignment1.othello;

/**
 * Determine whether the first player or second player has the advantage when
 * both are playing a Random Strategy.
 * 
 * Do this by creating two players which use a random strategy and have them
 * play each other for 10000 games. What is your conclusion, does the first or
 * second player have some advantage, at least for a random strategy? 
 * State the null hypothesis H0, the alternate hypothesis Ha and 
 * about which your experimental results support. Place your short report in
 * randomVsRandomReport.txt.
 * 
 * @author arnold
 *
 */
public class OthelloControllerRandomVSRandom {
	/**
	 * Run main to execute the simulation and print out the two line results.
	 * Output looks like 
	 * Probability P1 wins=.75 
	 * Probability P2 wins=.20
	 * @param args
	 */
    private final Othello othello;
    private final PlayerRandom p1;   // X
    private final PlayerRandom p2;   // O
    private final boolean ON_OFF;   // print boards/turns?

    public OthelloControllerRandomVSRandom(boolean ON_OFF) {
        this.ON_OFF = ON_OFF;
        this.othello = new Othello();
        this.p1 = new PlayerRandom(this.othello.getBoard(), OthelloBoard.P1);
        this.p2 = new PlayerRandom(this.othello.getBoard(), OthelloBoard.P2);
    }

    private void report() {
        if (!ON_OFF) return;
        String s = othello.getBoardString()
                + OthelloBoard.P1 + ":" + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    private void reportFinal() {
        if (!ON_OFF) return;
        String s = othello.getBoardString()
                + OthelloBoard.P1 + ":" + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWinner() + " won\n";
        System.out.println(s);
    }

    /** Plays one game; returns 'X', 'O', or OthelloBoard.EMPTY for a tie. */
    public char playOnce() {
        while (!othello.isGameOver()) {
            report();
            char turn = othello.getWhosTurn();

            if (turn == OthelloBoard.P1) {
                Move m = p1.getMove(); // may be null if no legal moves
                if (m == null) {
                    if (ON_OFF) System.out.println("X (Random) has no legal moves and passes.");
                } else {
                    if (ON_OFF) System.out.println("X (Random) makes move " + m);
                    othello.move(m.getRow(), m.getCol());
                }
            } else { // O's turn
                Move m = p2.getMove();
                if (m == null) {
                    if (ON_OFF) System.out.println("O (Random) has no legal moves and passes.");
                } else {
                    if (ON_OFF) System.out.println("O (Random) makes move " + m);
                    othello.move(m.getRow(), m.getCol());
                }
            }
        }
        reportFinal();
        return othello.getWinner();
    }
	public static void main(String[] args) {
		
		int p1wins = 0, p2wins = 0, numGames = 10000;
        for (int i = 0; i < numGames; i++) {
            // silent simulation game
            OthelloControllerRandomVSRandom oc = new OthelloControllerRandomVSRandom(false);
            char w = oc.playOnce();
            if (w == OthelloBoard.P1) p1wins++;
            else if (w == OthelloBoard.P2) p2wins++;

        }
        System.out.println("Games: " + numGames);
		System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
		System.out.println("Probability P2 wins=" + (float) p2wins / numGames);

	}
}
