package omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.enums;

/**
 * Trading status of the security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Active
     */
    ACTIVE((short) 1),

    /**
     * Halted
     */
    HALTED((short) 2),

    /**
     * Suspended
     */
    SUSPENDED((short) 3),

    /**
     * AoD Start
     */
    AOD_START((short) 8),

    /**
     * AoD Finish
     */
    AOD_FINISH((short) 24);

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingStatus(short wire) {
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
    public static TradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
