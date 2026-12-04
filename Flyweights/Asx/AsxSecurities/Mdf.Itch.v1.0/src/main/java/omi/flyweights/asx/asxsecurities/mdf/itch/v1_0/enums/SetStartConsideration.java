package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Start consideration.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SetStartConsideration {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final SetStartConsideration[] BY_WIRE = new SetStartConsideration[256];

    static {
        for (SetStartConsideration value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SetStartConsideration(short wire) {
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
    public static SetStartConsideration get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
