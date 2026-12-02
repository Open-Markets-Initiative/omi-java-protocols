package omi.flyweights.eurex.t7.xti.fbe.v12_0.enums;

/**
 * Defines the QuoteRequestRejectReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestRejectReason {

    /**
     * Exchange (Security) Closed
     */
    EXCHANGECLOSED((short) 2),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * Requested size too small
     */
    REQUESTEDSIZETOOSMALL((short) 100),

    /**
     * Requested size too big
     */
    REQUESTEDSIZETOOBIG((short) 101),

    /**
     * No valid quote from issuer
     */
    NOVALIDQUOTEFROMISSUER((short) 102),

    /**
     * Sold out
     */
    SOLDOUT((short) 103),

    /**
     * Trading restriction
     */
    TRADINGRESTRICTION((short) 104),

    /**
     * RequestForQuote request timed out
     */
    PENDINGREQUESTTIMEDOUT((short) 105),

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
