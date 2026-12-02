package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the AttributedQuote values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttributedQuote {

    /**
     * Do not attribute firm Executing Broker ID to this order (Default)
     */
    DO_NOT_ATTRIBUTE_FIRM_EXECUTING_BROKER_ID_TO_THIS_ORDER('N'),

    /**
     * Attribute firm Executing Broker ID to this order
     */
    ATTRIBUTE_FIRM_EXECUTING_BROKER_ID_TO_THIS_ORDER('Y'),

    /**
     * Attribute ClientID only.
     */
    ATTRIBUTE_CLIENT_ID_ONLY('C'),

    /**
     * Attribute both ClearingFirm (EFID) and ClientID
     */
    ATTRIBUTE_BOTH_CLEARINGFIRM_AND_CLIENTID('Z');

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
