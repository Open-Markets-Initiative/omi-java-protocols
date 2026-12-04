package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Collars type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CollarType {

    /**
     * Static
     */
    STATIC((short) 1),

    /**
     * Dynamic
     */
    DYNAMIC((short) 2);

    private static final CollarType[] BY_WIRE = new CollarType[256];

    static {
        for (CollarType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CollarType(short wire) {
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
    public static CollarType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
