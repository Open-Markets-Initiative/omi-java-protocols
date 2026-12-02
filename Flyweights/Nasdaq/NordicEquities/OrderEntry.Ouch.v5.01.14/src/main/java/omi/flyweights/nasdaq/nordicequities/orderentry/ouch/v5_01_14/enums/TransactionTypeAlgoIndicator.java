package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Market model typology level 3.9
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionTypeAlgoIndicator {

    /**
     * Algorithmic Trade
     */
    ALGORITHMIC_TRADE('H'),

    /**
     * No Algorithmic Trade
     */
    NO_ALGORITHMIC_TRADE('-');

    private static final TransactionTypeAlgoIndicator[] BY_WIRE = new TransactionTypeAlgoIndicator[256];

    static {
        for (TransactionTypeAlgoIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionTypeAlgoIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TransactionTypeAlgoIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
