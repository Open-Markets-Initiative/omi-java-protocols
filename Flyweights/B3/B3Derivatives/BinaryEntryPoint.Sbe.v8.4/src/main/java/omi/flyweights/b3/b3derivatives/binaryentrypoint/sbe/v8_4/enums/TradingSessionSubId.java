package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * tradingSessionSubID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * PAUSE
     */
    PAUSE((short) 2),

    /**
     * CLOSE
     */
    CLOSE((short) 4),

    /**
     * OPEN
     */
    OPEN((short) 17),

    /**
     * PRE_CLOSE
     */
    PRE_CLOSE((short) 18),

    /**
     * PRE_OPEN
     */
    PRE_OPEN((short) 21),

    /**
     * FINAL_CLOSING_CALL
     */
    FINAL_CLOSING_CALL((short) 101),

    /**
     * tradingSessionSubID
     */
    NO_VALUE((short) 0);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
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
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
