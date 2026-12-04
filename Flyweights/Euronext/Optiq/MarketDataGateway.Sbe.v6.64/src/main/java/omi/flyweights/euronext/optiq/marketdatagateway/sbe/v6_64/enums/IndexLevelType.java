package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

/**
 * indexLevelType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexLevelType {

    /**
     * Indicative_Index
     */
    INDICATIVE_INDEX((short) 0),

    /**
     * Official_Opening_Index
     */
    OFFICIAL_OPENING_INDEX((short) 1),

    /**
     * RealTime_Index
     */
    REAL_TIME_INDEX((short) 2),

    /**
     * Automatic_Indicative_Index
     */
    AUTOMATIC_INDICATIVE_INDEX((short) 3),

    /**
     * Preliminary_Reference_Index
     */
    PRELIMINARY_REFERENCE_INDEX((short) 4),

    /**
     * Closing_Reference_Index
     */
    CLOSING_REFERENCE_INDEX((short) 5),

    /**
     * Confirmed_Reference_Index
     */
    CONFIRMED_REFERENCE_INDEX((short) 6),

    /**
     * Options_Liquidation_Index
     */
    OPTIONS_LIQUIDATION_INDEX((short) 7);

    private static final IndexLevelType[] BY_WIRE = new IndexLevelType[256];

    static {
        for (IndexLevelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexLevelType(short wire) {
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
    public static IndexLevelType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
