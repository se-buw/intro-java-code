// @run
/** Pays with a MensaCard and catches the exception. */
public class MensaDemo {
    public static void main(String[] args) {
        MensaCard card = new MensaCard();
        // region main
        try {
            card.topUp(1000);
            card.pay(390);
            System.out.println("Paid. Left: " + MensaCard.format(card.getBalance()));
            card.pay(700);
            System.out.println("Paid again.");
        } catch (InsufficientFundsException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Please top up " + ex.getMissingCents() + " cents.");
        }
        System.out.println("Next customer.");
        // endregion
    }
}
