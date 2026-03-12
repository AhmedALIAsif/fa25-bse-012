public class Game {
    private Deck deck;
    private Player[] players;
    public Game(String[] playerNames) {
        deck=new Deck();
        deck.shuffle();
        players=new Player[playerNames.length];
        for (int i=0;i<playerNames.length;i++) {
            players[i]=new Player(playerNames[i]);
        }
    }
    public void playRound() {
        Card[] drawnCards=new Card[players.length];
        for (int i=0;i<players.length;i++) {
            drawnCards[i]=deck.drawCard();
            players[i].addCardToHand(drawnCards[i]);
            System.out.println(players[i].getName()+" drew: "+drawnCards[i]);
        }
        String highestRank = "Ace"; 
        for (Card card:drawnCards) {
            if (isHigherRank(card.getRANK(),highestRank)) {
                highestRank=card.getRANK();
            } }
        for (int i=0;i<players.length;i++) {
            if (drawnCards[i].getRANK().equals(highestRank)) {
                players[i].incrementScore();
            }
        }
        System.out.println("Round results:");
        for (Player player:players) {
            System.out.println(player);
        }
    }
    private boolean isHigherRank(String rank1,String rank2) {
        String[] rankOrder={"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
        int rank1Index=-1,rank2Index=-1;
        for (int i=0;i<rankOrder.length;i++) {
            if (rankOrder[i].equals(rank1)) {
                rank1Index=i;
            }
            if (rankOrder[i].equals(rank2)) {
                rank2Index=i;
            }
        }
        return rank1Index>rank2Index;
    }
    public void displayWinner() {
        Player winner=players[0];
        for (Player player:players) {
            if (player.getScore()>winner.getScore()) {
                winner=player;
            }
        }
        System.out.println("The winner is: "+winner.getName()+" with "+winner.getScore()+" points!");
    }
}
class Player{
    private String name;
    private int score;
    private Card hand;
    public Player(String name) {
        this.name=name;
        this.score=0;
    }
    public void addCardToHand(Card card) {
        this.hand=card;
    }
    public Card getHand() {
        return hand;
    }
    public void incrementScore() {
        this.score++;
    }
    public int getScore() {
        return score;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        return String.format("%s - Score: %d", name, score);
    }
}