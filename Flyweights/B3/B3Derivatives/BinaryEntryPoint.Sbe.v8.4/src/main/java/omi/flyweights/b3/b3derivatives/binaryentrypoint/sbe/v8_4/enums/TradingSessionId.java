package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * tradingSessionID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionId {

    /**
     * REGULAR_DAY_SESSION
     */
    REGULAR_DAY_SESSION((short) 1),

    /**
     * NON_REGULAR_SESSION
     */
    NON_REGULAR_SESSION((short) 6),

    /**
     * tradingSessionID
     */
    NO_VALUE((short) 0);

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionId(short wire) {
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
    public static TradingSessionId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
