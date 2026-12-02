package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * flexAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FlexAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * flexAllowed
     */
    NO_VALUE((short) 255);

    private static final FlexAllowed[] BY_WIRE = new FlexAllowed[256];

    static {
        for (FlexAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FlexAllowed(short wire) {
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
    public static FlexAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
