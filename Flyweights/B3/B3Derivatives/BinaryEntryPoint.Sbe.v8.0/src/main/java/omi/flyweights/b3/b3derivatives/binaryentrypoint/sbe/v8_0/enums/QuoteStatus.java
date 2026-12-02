package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * quoteStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteStatus {

    /**
     * EXPIRED
     */
    EXPIRED((short) 7),

    /**
     * ACCEPTED
     */
    ACCEPTED((short) 0),

    /**
     * REJECTED
     */
    REJECTED((short) 5),

    /**
     * QUOTE_NOT_FOUND
     */
    QUOTE_NOT_FOUND((short) 9),

    /**
     * PENDING
     */
    PENDING((short) 10),

    /**
     * PASS
     */
    PASS((short) 11),

    /**
     * CANCELED
     */
    CANCELED((short) 17);

    private static final QuoteStatus[] BY_WIRE = new QuoteStatus[256];

    static {
        for (QuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteStatus(short wire) {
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
    public static QuoteStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
