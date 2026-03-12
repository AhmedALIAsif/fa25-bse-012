import java.util.Random;
public class Deck {
    private Card[] cards;
    private String[] suits={"Clubs", "Spades", "Diamonds", "Hearts"};
    private String[] ranks={"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    public Deck() {
        cards=new Card[52];
        int counter=0;
        for (String suit:suits) {
            for (String rank:ranks) {
                cards[counter++]=new Card(suit, rank);
            }
        }
    }
    public void shuffle() {
        Random random=new Random();
        for (int i=0;i<10000;i++) {
            int index1=random.nextInt(52);
            int index2=random.nextInt(52);
            Card temp=cards[index1];
            cards[index1]=cards[index2];
            cards[index2]=temp;
        }
    }
    public Card drawCard() {
        if (cards.length > 0) {
            Card drawnCard=cards[0];
            return drawnCard;
        } return null;
    }
    public void displayDeck() {
        for (Card card:cards) {
            System.out.println(card);
        }
    }
}