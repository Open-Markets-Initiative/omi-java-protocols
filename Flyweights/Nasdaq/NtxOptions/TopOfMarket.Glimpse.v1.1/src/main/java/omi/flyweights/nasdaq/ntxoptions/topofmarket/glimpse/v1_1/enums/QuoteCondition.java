package omi.flyweights.nasdaq.ntxoptions.topofmarket.glimpse.v1_1.enums;

/**
 * Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * regular quote/autox eligible
     */
    REGULAR_QUOTEAUTOX_ELIGIBLE(' '),

    /**
     * Ask side not firm bid side firm
     */
    ASK_SIDE_NOT_FIRM_BID_SIDE_FIRM('X'),

    /**
     * Bid side not firm ask side firm
     */
    BID_SIDE_NOT_FIRM_ASK_SIDE_FIRM('Y');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
