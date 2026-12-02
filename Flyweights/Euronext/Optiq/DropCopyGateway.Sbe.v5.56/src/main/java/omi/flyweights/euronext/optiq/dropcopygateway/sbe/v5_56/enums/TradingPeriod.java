package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums;

/**
 * tradingPeriod
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPeriod {

    /**
     * Opening
     */
    OPENING((short) 1),

    /**
     * Standard
     */
    STANDARD((short) 2),

    /**
     * Closing
     */
    CLOSING((short) 3),

    /**
     * tradingPeriod
     */
    NO_VALUE((short) 255);

    private static final TradingPeriod[] BY_WIRE = new TradingPeriod[256];

    static {
        for (TradingPeriod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingPeriod(short wire) {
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
    public static TradingPeriod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
