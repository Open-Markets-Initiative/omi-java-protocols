package omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.enums;

/**
 * Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Regular Quote/Autox Eligible
     */
    REGULAR_QUOTE_AUTOX_ELIGIBLE(' '),

    /**
     * Ask Side Not Firm, Bid Side Firm
     */
    ASK_SIDE_NOT_FIRM_BID_SIDE_FIRM('X'),

    /**
     * Bid Side Not Firm, Ask Side Firm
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
