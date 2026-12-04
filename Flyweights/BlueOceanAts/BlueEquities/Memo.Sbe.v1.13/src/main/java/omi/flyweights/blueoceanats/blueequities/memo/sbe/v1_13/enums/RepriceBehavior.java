package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Defines the reprice behavior when the market is locked or crossed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepriceBehavior {

    /**
     * RepriceLockCancelCross
     */
    REPRICE_LOCK_CANCEL_CROSS((short) 1),

    /**
     * RepriceLockRepriceCross
     */
    REPRICE_LOCK_REPRICE_CROSS((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * RepriceBehavior
     */
    NO_VALUE((short) 255);

    private static final RepriceBehavior[] BY_WIRE = new RepriceBehavior[256];

    static {
        for (RepriceBehavior value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RepriceBehavior(short wire) {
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
    public static RepriceBehavior get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
