package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums;

/**
 * Business Trading State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSession {

    /**
     * Day
     */
    DAY((short) 1),

    /**
     * Morning
     */
    MORNING((short) 2),

    /**
     * Afternoon
     */
    AFTERNOON((short) 3),

    /**
     * After Hours
     */
    AFTER_HOURS((short) 4);

    private static final TradingSession[] BY_WIRE = new TradingSession[256];

    static {
        for (TradingSession value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSession(short wire) {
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
    public static TradingSession get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
