/** A checked exception: the Mensa card does not hold enough money. */
@SuppressWarnings("serial")
// region class
public class InsufficientFundsException extends Exception {
    private final int missingCents;

    public InsufficientFundsException(int missingCents) {
        super("Missing " + MensaCard.format(missingCents));
        this.missingCents = missingCents;
    }

    public int getMissingCents() {
        return missingCents;
    }
}
// endregion
