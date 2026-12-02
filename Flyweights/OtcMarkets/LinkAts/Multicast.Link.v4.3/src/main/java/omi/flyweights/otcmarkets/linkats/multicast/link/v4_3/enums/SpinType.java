package omi.flyweights.otcmarkets.linkats.multicast.link.v4_3.enums;

/**
 * Spin type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SpinType {

    /**
     * Reference spin cycle
     */
    REFERENCE((short) 1),

    /**
     * Market data spin cycle
     */
    MARKET_DATA((short) 2),

    /**
     * Opening spin cycle
     */
    OPENING((short) 3);

    private static final SpinType[] BY_WIRE = new SpinType[256];

    static {
        for (SpinType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SpinType(short wire) {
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
    public static SpinType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
