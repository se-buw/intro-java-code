/** The Mensa card of lecture 08, now with exceptions: invalid top-ups and missing money are reported. */
public class MensaCard {
    public static final int MAX_BALANCE = 15000;  // cents

    private int balance;  // cents, 0 to MAX_BALANCE

    public int getBalance() {
        return balance;
    }

    // region topup
    public void topUp(int cents) {
        if (cents <= 0) {
            throw new IllegalArgumentException("Top-up must be positive: " + cents);
        }
        if (balance + cents > MAX_BALANCE) {
            throw new IllegalArgumentException("Top-up too high: " + cents);
        }
        balance += cents;
    }
    // endregion

    // region pay
    public void pay(int cents) throws InsufficientFundsException {
        if (cents <= 0) {
            throw new IllegalArgumentException("Payment must be positive: " + cents);
        }
        if (cents > balance) {
            throw new InsufficientFundsException(cents - balance);
        }
        balance -= cents;
    }
    // endregion

    public static String format(int cents) {
        return "%d.%02d EUR".formatted(cents / 100, cents % 100);
    }
}
