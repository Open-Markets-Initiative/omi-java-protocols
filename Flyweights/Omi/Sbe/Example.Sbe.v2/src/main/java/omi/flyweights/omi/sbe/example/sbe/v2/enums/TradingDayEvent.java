package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * TradingDayEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingDayEvent {

    /**
     * A trading day starts: its date is the day in force from here.
     */
    START((short) 1),

    /**
     * The trading day ends: its date is the day that ended.
     */
    END((short) 2),

    /**
     * A test session starts (no trading day): its date is the day in force.
     */
    TEST_START((short) 3),

    /**
     * A test session ends: its date is the day in force.
     */
    TEST_END((short) 4),

    /**
     * Not set.
     */
    UNSET((short) 255);

    private static final TradingDayEvent[] BY_WIRE = new TradingDayEvent[256];

    static {
        for (TradingDayEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingDayEvent(short wire) {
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
    public static TradingDayEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
