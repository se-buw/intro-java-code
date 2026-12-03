/** Private fields cannot be used outside their class. */
public class PrivateAccess {
    public static void main(String[] args) {
        MensaCard card = new MensaCard();
        card.balance = 100000;
    }
}
