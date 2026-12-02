package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums;

/**
 * Indicates an Imbalance Freeze for the auction.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FreezeStatus {

    /**
     * Imbalance Freeze Not In Effect
     */
    IMBALANCE_FREEZE_NOT_IN_EFFECT((short) 0),

    /**
     * Imbalance Freeze Is In Effect
     */
    IMBALANCE_FREEZE_IS_IN_EFFECT((short) 1);

    private static final FreezeStatus[] BY_WIRE = new FreezeStatus[256];

    static {
        for (FreezeStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FreezeStatus(short wire) {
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
    public static FreezeStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
