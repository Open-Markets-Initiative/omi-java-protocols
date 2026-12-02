package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * crossingOrderOptionsAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossingOrderOptionsAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * crossingOrderOptionsAllowed
     */
    NO_VALUE((short) 255);

    private static final CrossingOrderOptionsAllowed[] BY_WIRE = new CrossingOrderOptionsAllowed[256];

    static {
        for (CrossingOrderOptionsAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossingOrderOptionsAllowed(short wire) {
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
    public static CrossingOrderOptionsAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
