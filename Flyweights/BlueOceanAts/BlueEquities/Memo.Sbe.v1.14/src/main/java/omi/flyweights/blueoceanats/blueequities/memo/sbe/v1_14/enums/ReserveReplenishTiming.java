package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * Defines the replenishment timing behavior for a reserve order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReserveReplenishTiming {

    /**
     * Immediate
     */
    IMMEDIATE((short) 1),

    /**
     * Random
     */
    RANDOM((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * ReserveReplenishTiming
     */
    NO_VALUE((short) 255);

    private static final ReserveReplenishTiming[] BY_WIRE = new ReserveReplenishTiming[256];

    static {
        for (ReserveReplenishTiming value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReserveReplenishTiming(short wire) {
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
    public static ReserveReplenishTiming get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
