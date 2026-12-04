package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Type of Quote Request.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestType {

    /**
     * Manual A Single Quote Request
     */
    MANUAL_A_SINGLE_QUOTE_REQUEST((short) 1),

    /**
     * Auto A Streaming Quote Request
     */
    AUTO_A_STREAMING_QUOTE_REQUEST((short) 2);

    private static final QuoteRequestType[] BY_WIRE = new QuoteRequestType[256];

    static {
        for (QuoteRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRequestType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
