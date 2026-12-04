package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the TradingSessionId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionId {

    /**
     * Day
     */
    DAY((short) 1),

    /**
     * Morning
     */
    MORNING((short) 3),

    /**
     * Evening
     */
    EVENING((short) 5),

    /**
     * After Hours
     */
    AFTER_HOURS((short) 6),

    /**
     * Holiday
     */
    HOLIDAY((short) 7),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
