package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_0.enums;

/**
 * Lot Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LotType {

    /**
     * Round Lot
     */
    ROUND_LOT((short) 2);

    private static final LotType[] BY_WIRE = new LotType[256];

    static {
        for (LotType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LotType(short wire) {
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
    public static LotType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
