package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * ordType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdTypeOptional {

    /**
     * Market
     */
    MARKET((short) 1),

    /**
     * Limit
     */
    LIMIT((short) 2),

    /**
     * Stop
     */
    STOP((short) 3),

    /**
     * StopLimit
     */
    STOP_LIMIT((short) 4),

    /**
     * ordType
     */
    NO_VALUE((short) 255);

    private static final OrdTypeOptional[] BY_WIRE = new OrdTypeOptional[256];

    static {
        for (OrdTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdTypeOptional(short wire) {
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
    public static OrdTypeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
