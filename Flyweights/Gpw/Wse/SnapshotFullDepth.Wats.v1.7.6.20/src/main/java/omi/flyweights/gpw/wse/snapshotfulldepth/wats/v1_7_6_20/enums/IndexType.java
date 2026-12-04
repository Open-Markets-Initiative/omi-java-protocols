package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Index product classification
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexType {

    /**
     * WSE index from the main or alternative markets
     */
    W((short) 1),

    /**
     * External index
     */
    Z((short) 2),

    /**
     * Another WSE information product
     */
    V((short) 3),

    /**
     * WSE strategy dividend point index
     */
    M((short) 4),

    /**
     * WSE strategy index of short type
     */
    S((short) 5),

    /**
     * WSE strategy index of leverage type
     */
    L((short) 6);

    private static final IndexType[] BY_WIRE = new IndexType[256];

    static {
        for (IndexType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexType(short wire) {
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
    public static IndexType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
