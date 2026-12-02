package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Defines the AttributedQuote values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttributedQuote {

    /**
     * Do Not Attribute Firm Executing Broker Id
     */
    DO_NOT_ATTRIBUTE_FIRM_EXECUTING_BROKER_ID('N'),

    /**
     * Attribute Firm Executing Broker Id
     */
    ATTRIBUTE_FIRM_EXECUTING_BROKER_ID('Y'),

    /**
     * Attribute Client Id Only
     */
    ATTRIBUTE_CLIENT_ID_ONLY('C'),

    /**
     * Attribute Both Clearing Firm And Client Id
     */
    ATTRIBUTE_BOTH_CLEARING_FIRM_AND_CLIENT_ID('Z');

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
