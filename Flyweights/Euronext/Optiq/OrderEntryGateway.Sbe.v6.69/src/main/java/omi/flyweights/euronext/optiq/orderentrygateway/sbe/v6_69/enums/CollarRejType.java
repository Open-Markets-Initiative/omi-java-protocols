package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums;

/**
 * collarRejType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CollarRejType {

    /**
     * Low_dynamic_collar
     */
    LOW_DYNAMIC_COLLAR((short) 1),

    /**
     * High_dynamic_collar
     */
    HIGH_DYNAMIC_COLLAR((short) 2),

    /**
     * Low_static_collar
     */
    LOW_STATIC_COLLAR((short) 3),

    /**
     * High_static_collar
     */
    HIGH_STATIC_COLLAR((short) 4),

    /**
     * collarRejType
     */
    NO_VALUE((short) 255);

    private static final CollarRejType[] BY_WIRE = new CollarRejType[256];

    static {
        for (CollarRejType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CollarRejType(short wire) {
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
    public static CollarRejType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
