package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * securityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * TRADING_HALT
     */
    TRADING_HALT((short) 2),

    /**
     * NO_OPEN
     */
    NO_OPEN((short) 4),

    /**
     * READY_TO_TRADE
     */
    READY_TO_TRADE((short) 17),

    /**
     * FORBIDDEN
     */
    FORBIDDEN((short) 18),

    /**
     * UNKNOWN_OR_INVALID
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * PRE_OPEN
     */
    PRE_OPEN((short) 21),

    /**
     * FINAL_CLOSING_CALL
     */
    FINAL_CLOSING_CALL((short) 101),

    /**
     * RESERVED
     */
    RESERVED((short) 110),

    /**
     * securityTradingStatus
     */
    NO_VALUE((short) 0);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
