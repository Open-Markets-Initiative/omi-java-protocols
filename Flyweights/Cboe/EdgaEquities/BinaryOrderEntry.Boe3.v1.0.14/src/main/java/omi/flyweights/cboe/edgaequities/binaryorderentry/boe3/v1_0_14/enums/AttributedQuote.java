package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * Allows for an order to be attributed to a firm's MPID or optionally RTAL (for retail firms) in Cboe market data feeds
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttributedQuote {

    /**
     * Do Not Attribute Firm Mpid To This Order
     */
    DO_NOT_ATTRIBUTE_FIRM_MPID_TO_THIS_ORDER('N'),

    /**
     * Attribute Firm Mpid To This Order
     */
    ATTRIBUTE_FIRM_MPID_TO_THIS_ORDER('Y'),

    /**
     * Attribute Rtal To This Order
     */
    ATTRIBUTE_RTAL_TO_THIS_ORDER('R');

    private static final AttributedQuote[] BY_WIRE = new AttributedQuote[256];

    static {
        for (AttributedQuote value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AttributedQuote(char wire) {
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
    public static AttributedQuote get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
