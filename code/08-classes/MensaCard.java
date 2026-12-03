/** A Mensa card with a balance in cents that can never become negative or exceed the maximum. */
public class MensaCard {
    // region card
    public static final int MAX_BALANCE = 15000;

    private int balance;  // cents, 0 to MAX_BALANCE

    public int getBalance() {
        return balance;
    }
    public void topUp(int cents) {
        if (cents > 0
                && balance + cents <= MAX_BALANCE) {
            balance += cents;
        }
    }
    public boolean pay(int cents) {
        if (cents > 0 && cents <= balance) {
            balance -= cents;
            return true;
        }
        return false;
    }
    // endregion
}
