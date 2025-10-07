package ca.utoronto.utm.assignment1.othello;

/**
 * The goal here is to print out the probability that Random wins and Greedy
 * wins as a result of playing 10000 games against each other with P1=Random and
 * P2=Greedy. What is your conclusion, which is the better strategy?
 * @author arnold
 *
 */
public class OthelloControllerRandomVSGreedy {
    protected final Othello othello;
    private final PlayerRandom p1;   // X
    private final PlayerGreedy p2;   // O
    private final boolean on_off;   // print boards/turns?
	/**
	 * Run main to execute the simulation and print out the two line results.
	 * Output looks like: 
	 * Probability P1 wins=.75 
	 * Probability P2 wins=.20
	 * @param args
	 */
    public OthelloControllerRandomVSGreedy(boolean on_off) {
        this.on_off = on_off;
        this.othello = new Othello();
        this.p1 = new PlayerRandom(this.othello.getBoard(), OthelloBoard.P1);
        this.p2 = new PlayerGreedy(this.othello.getBoard(), OthelloBoard.P2);
    }

    private void report() {
        if (!on_off) {
            return;
        }
        String s = othello.getBoardString()
                + OthelloBoard.P1 + ":" + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    private void reportFinal() {
        if (!on_off) {
            return;
        }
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
                Move m = p1.getMove();
                if (m == null) { if (on_off) System.out.println("X (Random) passes."); }
                else {
                    if (on_off) System.out.println("X (Random) " + m);
                    othello.move(m.getRow(), m.getCol());
                }
            } else {
                Move m = p2.getMove();
                if (m == null) { if (on_off) System.out.println("O (Greedy) passes."); }
                else {
                    if (on_off) System.out.println("O (Greedy) " + m);
                    othello.move(m.getRow(), m.getCol());
                }
            }
        }
        reportFinal();
        return othello.getWinner();
    }

    public static void main(String[] args) {
        int p1wins = 0, p2wins = 0, ties = 0;
        int numGames = 1000; // adjust as you like

        for (int i = 0; i < numGames; i++) {
            // silent game (no console spam)
            OthelloControllerRandomVSGreedy oc = new OthelloControllerRandomVSGreedy(false);
            char w = oc.playOnce();
            if (w == OthelloBoard.P1) p1wins++;
            else if (w == OthelloBoard.P2) p2wins++;

        }

        System.out.println("Games: " + numGames);
        System.out.println("P(X) wins = " + (p1wins / (double) numGames));
        System.out.println("P(O) wins = " + (p2wins / (double) numGames));
    }
}
