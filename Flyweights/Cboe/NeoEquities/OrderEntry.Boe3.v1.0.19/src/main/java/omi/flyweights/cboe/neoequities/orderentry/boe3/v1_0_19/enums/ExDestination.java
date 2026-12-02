package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Destination book of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExDestination {

    /**
     * Crossing Facility
     */
    CROSSING_FACILITY('C'),

    /**
     * Neo D
     */
    NEO_D('D'),

    /**
     * Neo L
     */
    NEO_L('L'),

    /**
     * Neo N
     */
    NEO_N('N'),

    /**
     * Sst
     */
    SST('S');

    private static final ExDestination[] BY_WIRE = new ExDestination[256];

    static {
        for (ExDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExDestination(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExDestination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
