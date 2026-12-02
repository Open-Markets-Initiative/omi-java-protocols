package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * blockDetailsBlockType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BlockDetailsBlockType {

    /**
     * Regular
     */
    REGULAR((short) 0),

    /**
     * PNC
     */
    PNC((short) 1),

    /**
     * DP
     */
    DP((short) 2),

    /**
     * LIS
     */
    LIS((short) 3);

    private static final BlockDetailsBlockType[] BY_WIRE = new BlockDetailsBlockType[256];

    static {
        for (BlockDetailsBlockType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BlockDetailsBlockType(short wire) {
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
    public static BlockDetailsBlockType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
