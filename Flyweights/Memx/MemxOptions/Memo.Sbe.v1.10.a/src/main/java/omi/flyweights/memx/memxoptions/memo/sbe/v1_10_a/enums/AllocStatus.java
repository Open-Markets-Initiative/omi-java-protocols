package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Status of request (Accepted or Rejected)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 0),

    /**
     * BlockLevelReject
     */
    BLOCK_LEVEL_REJECT((short) 1),

    /**
     * AccountLevelReject
     */
    ACCOUNT_LEVEL_REJECT((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final AllocStatus[] BY_WIRE = new AllocStatus[256];

    static {
        for (AllocStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AllocStatus(short wire) {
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
    public static AllocStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
