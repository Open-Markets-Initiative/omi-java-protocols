package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums;

/**
 * Level the statistics relate to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatisticsType {

    /**
     * Market
     */
    MARKET((short) 0),

    /**
     * Sector
     */
    SECTOR((short) 1),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE((short) 2);

    private static final StatisticsType[] BY_WIRE = new StatisticsType[256];

    static {
        for (StatisticsType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatisticsType(short wire) {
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
    public static StatisticsType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
