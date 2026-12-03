// @run
/** Uses a MensaCard only through its public methods. */
public class TestMensaCard {
    public static void main(String[] args) {
        // region test
        MensaCard card = new MensaCard();
        card.topUp(1000);
        System.out.println("pay 3.90: " + card.pay(390));
        System.out.println("pay 7.00: " + card.pay(700));
        card.topUp(-5000);   // ignored: negative
        card.topUp(15000);   // ignored: over MAX_BALANCE
        System.out.println("balance:  " + card.getBalance());
        // endregion
    }
}
