package omi.flyweights.eurex.t7.xti.fbe.v10_0.enums;

/**
 * Defines the QuoteRequestRejectReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestRejectReason {

    /**
     * Exchange (Security) Closed
     */
    EXCHANGE_CLOSED((short) 2),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * Requested size too small
     */
    REQUESTED_SIZE_TOO_SMALL((short) 100),

    /**
     * Requested size too big
     */
    REQUESTED_SIZE_TOO_BIG((short) 101),

    /**
     * No valid quote from issuer
     */
    NO_VALID_QUOTE_FROM_ISSUER((short) 102),

    /**
     * Sold out
     */
    SOLD_OUT((short) 103),

    /**
     * Trading restriction
     */
    TRADING_RESTRICTION((short) 104),

    /**
     * RequestForQuote request timed out
     */
    PENDING_REQUEST_TIMED_OUT((short) 105),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteRequestRejectReason[] BY_WIRE = new QuoteRequestRejectReason[256];

    static {
        for (QuoteRequestRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRequestRejectReason(short wire) {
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
    public static QuoteRequestRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
