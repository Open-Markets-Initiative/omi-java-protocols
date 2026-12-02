package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Allows for an order to be attributed to a firm's Executing Broker ID in Cboe market data feeds
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttributedQuote {

    /**
     * Do Not Attribute Firm Executing Broker Id To This Order
     */
    DO_NOT_ATTRIBUTE_FIRM_EXECUTING_BROKER_ID_TO_THIS_ORDER('N'),

    /**
     * Attribute Firm Executing Broker Id To This Order
     */
    ATTRIBUTE_FIRM_EXECUTING_BROKER_ID_TO_THIS_ORDER('Y'),

    /**
     * Attribute Client Id Only
     */
    ATTRIBUTE_CLIENT_ID_ONLY('C'),

    /**
     * Attribute Both Clearing Firm Efid And Client Id
     */
    ATTRIBUTE_BOTH_CLEARING_FIRM_EFID_AND_CLIENT_ID('Z');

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
