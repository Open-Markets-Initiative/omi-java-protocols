package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Underlying type of index
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexUnderlyingType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Index
     */
    INDEX((short) 2),

    /**
     * Reference Rate
     */
    REFERENCE_RATE((short) 3);

    private static final IndexUnderlyingType[] BY_WIRE = new IndexUnderlyingType[256];

    static {
        for (IndexUnderlyingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexUnderlyingType(short wire) {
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
    public static IndexUnderlyingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
