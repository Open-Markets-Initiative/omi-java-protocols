package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Signals the start of the next Global day or a Global day roll
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingEvent {

    /**
     * Global Day has been rolled and daily elements were reset
     */
    GLOBAL_DAY_ROLL((short) 4);

    private static final SecurityTradingEvent[] BY_WIRE = new SecurityTradingEvent[256];

    static {
        for (SecurityTradingEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingEvent(short wire) {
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
    public static SecurityTradingEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
