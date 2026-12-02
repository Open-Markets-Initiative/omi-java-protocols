package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * udsOptionsAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UdsOptionsAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * udsOptionsAllowed
     */
    NO_VALUE((short) 255);

    private static final UdsOptionsAllowed[] BY_WIRE = new UdsOptionsAllowed[256];

    static {
        for (UdsOptionsAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UdsOptionsAllowed(short wire) {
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
    public static UdsOptionsAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
