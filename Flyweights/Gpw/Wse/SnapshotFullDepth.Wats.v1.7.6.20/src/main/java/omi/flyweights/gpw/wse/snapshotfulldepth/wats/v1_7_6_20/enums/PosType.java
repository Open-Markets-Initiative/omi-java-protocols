package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of quantity returned
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PosType {

    /**
     * Start-of-Day Qty
     */
    SOD((short) 1),

    /**
     * Intraday Qty
     */
    ITD((short) 2),

    /**
     * End-of-Day Qty
     */
    FIN((short) 3);

    private static final PosType[] BY_WIRE = new PosType[256];

    static {
        for (PosType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PosType(short wire) {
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
    public static PosType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
