public class Demo {
    public static void main(String[] args) {
        String[] playerNames = {"Ahmed", "Ali", "Shah"};
        Game game = new Game(playerNames);
        int rounds=5;
        for (int i = 0;i<rounds;i++) {
            System.out.println("Round "+(i + 1));
            game.playRound();
            System.out.println();
        }
        game.displayWinner();
    }
}