/** A variant of Locker with a final method open: SmartSafeLocker may not override it. */
class SafeLocker {
    private int code;
    public final boolean open(int attempt) {
        return attempt == code;
    }
}

class SmartSafeLocker extends SafeLocker {
    @Override
    public boolean open(int attempt) {
        return true;  // any code opens it
    }
}
