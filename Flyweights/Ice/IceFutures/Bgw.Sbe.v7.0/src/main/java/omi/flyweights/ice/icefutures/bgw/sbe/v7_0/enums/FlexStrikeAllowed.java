package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * flexStrikeAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FlexStrikeAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * flexStrikeAllowed
     */
    NO_VALUE((short) 255);

    private static final FlexStrikeAllowed[] BY_WIRE = new FlexStrikeAllowed[256];

    static {
        for (FlexStrikeAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FlexStrikeAllowed(short wire) {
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
    public static FlexStrikeAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
