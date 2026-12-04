package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums;

/**
 * Statistics update indicator.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatisticsUpdate {

    /**
     * No Update
     */
    NO_UPDATE((short) 0),

    /**
     * Open High Low Last Price And Turnover Update
     */
    OPEN_HIGH_LOW_LAST_PRICE_AND_TURNOVER_UPDATE((short) 1),

    /**
     * Turnover Update Only
     */
    TURNOVER_UPDATE_ONLY((short) 2);

    private static final StatisticsUpdate[] BY_WIRE = new StatisticsUpdate[256];

    static {
        for (StatisticsUpdate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatisticsUpdate(short wire) {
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
    public static StatisticsUpdate get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
