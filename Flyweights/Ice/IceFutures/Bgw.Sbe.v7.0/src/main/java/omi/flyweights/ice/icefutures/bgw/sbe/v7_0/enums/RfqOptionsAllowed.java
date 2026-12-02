package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * rfqOptionsAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqOptionsAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * rfqOptionsAllowed
     */
    NO_VALUE((short) 255);

    private static final RfqOptionsAllowed[] BY_WIRE = new RfqOptionsAllowed[256];

    static {
        for (RfqOptionsAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqOptionsAllowed(short wire) {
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
    public static RfqOptionsAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
