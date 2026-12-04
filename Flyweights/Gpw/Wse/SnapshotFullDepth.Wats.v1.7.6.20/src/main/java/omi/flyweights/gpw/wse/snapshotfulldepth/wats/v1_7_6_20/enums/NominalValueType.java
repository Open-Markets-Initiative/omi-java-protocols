package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of the product's nominal value (no nominal, constant or unknown)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NominalValueType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Indicates that the security has a constant nominal value
     */
    CONSTANT((short) 2);

    private static final NominalValueType[] BY_WIRE = new NominalValueType[256];

    static {
        for (NominalValueType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NominalValueType(short wire) {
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
    public static NominalValueType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
