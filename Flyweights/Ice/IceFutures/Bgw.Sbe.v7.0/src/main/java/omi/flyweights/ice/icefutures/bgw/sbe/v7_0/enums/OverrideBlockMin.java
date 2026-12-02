package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * overrideBlockMin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OverrideBlockMin {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * overrideBlockMin
     */
    NO_VALUE((short) 255);

    private static final OverrideBlockMin[] BY_WIRE = new OverrideBlockMin[256];

    static {
        for (OverrideBlockMin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OverrideBlockMin(short wire) {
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
    public static OverrideBlockMin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
