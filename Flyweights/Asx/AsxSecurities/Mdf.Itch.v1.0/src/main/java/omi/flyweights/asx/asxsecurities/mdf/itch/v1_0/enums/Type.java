package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Limit type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * Price Limits
     */
    PRICE_LIMITS((short) 1),

    /**
     * Circuit Breaker Limits
     */
    CIRCUIT_BREAKER_LIMITS((short) 2);

    private static final Type[] BY_WIRE = new Type[256];

    static {
        for (Type value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Type(short wire) {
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
    public static Type get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
