/** Calls a method that declares a checked exception, without handling it. */
public class Unreported {
    public static void main(String[] args) {
        MensaCard card = new MensaCard();
        card.topUp(1000);
        card.pay(390);
    }
}
