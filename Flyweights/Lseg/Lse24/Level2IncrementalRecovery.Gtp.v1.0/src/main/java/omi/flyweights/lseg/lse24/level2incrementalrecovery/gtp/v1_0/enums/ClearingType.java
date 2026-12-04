package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * Indicates the settlement mode of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingType {

    /**
     * Not Cleared
     */
    NOT_CLEARED((short) 0),

    /**
     * Cleared
     */
    CLEARED((short) 1);

    private static final ClearingType[] BY_WIRE = new ClearingType[256];

    static {
        for (ClearingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearingType(short wire) {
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
    public static ClearingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
