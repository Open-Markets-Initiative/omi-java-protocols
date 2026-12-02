package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums;

/**
 * Lot Type. Values: 0 = Undefined, 1 = Odd Lot, 2 = Round Lot, 3 = Block Lot, 4 = All or None Lot
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LotType {

    /**
     * Undefined
     */
    UNDEFINED((short) 0),

    /**
     * Odd Lot
     */
    ODD_LOT((short) 1),

    /**
     * Round Lot
     */
    ROUND_LOT((short) 2),

    /**
     * Block Lot
     */
    BLOCK_LOT((short) 3),

    /**
     * All or None Lot
     */
    ALL_OR_NONE_LOT((short) 4);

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
