package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * Status details
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatusDetails {

    /**
     * Acknowledgement
     */
    ACKNOWLEDGEMENT((short) 0),

    /**
     * Security Suspended
     */
    SECURITY_SUSPENDED((short) 1),

    /**
     * Security Halted
     */
    SECURITY_HALTED((short) 2),

    /**
     * Unsupported Security
     */
    UNSUPPORTED_SECURITY((short) 3),

    /**
     * Invalid Market Maker
     */
    INVALID_MARKET_MAKER((short) 4),

    /**
     * Invalid Side
     */
    INVALID_SIDE((short) 5),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY((short) 6),

    /**
     * Not Supported
     */
    NOT_SUPPORTED((short) 8),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE((short) 9),

    /**
     * Internal Error
     */
    INTERNAL_ERROR((short) 10),

    /**
     * Not Authorised
     */
    NOT_AUTHORISED((short) 11),

    /**
     * Market Closed
     */
    MARKET_CLOSED((short) 12),

    /**
     * Session Closed
     */
    SESSION_CLOSED((short) 13);

    private static final StatusDetails[] BY_WIRE = new StatusDetails[256];

    static {
        for (StatusDetails value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatusDetails(short wire) {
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
    public static StatusDetails get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
