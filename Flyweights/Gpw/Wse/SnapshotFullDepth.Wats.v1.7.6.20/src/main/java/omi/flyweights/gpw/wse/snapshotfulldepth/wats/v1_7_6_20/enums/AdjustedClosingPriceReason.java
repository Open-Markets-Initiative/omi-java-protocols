package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Reason for adjusting the Closing Price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AdjustedClosingPriceReason {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Dividend
     */
    DIVIDEND((short) 2),

    /**
     * Issue Right
     */
    ISSUE_RIGHT((short) 3),

    /**
     * Split
     */
    SPLIT((short) 4),

    /**
     * Reverse Split
     */
    REVERSE_SPLIT((short) 5),

    /**
     * Bonus
     */
    BONUS((short) 6),

    /**
     * Spin-Off
     */
    SPIN_OFF((short) 7),

    /**
     * Tick Size Change
     */
    TICK_SIZE_CHANGE((short) 8),

    /**
     * Order Purge
     */
    ORDER_PURGE((short) 9),

    /**
     * Other reason
     */
    OTHER_REASON((short) 10);

    private static final AdjustedClosingPriceReason[] BY_WIRE = new AdjustedClosingPriceReason[256];

    static {
        for (AdjustedClosingPriceReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AdjustedClosingPriceReason(short wire) {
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
    public static AdjustedClosingPriceReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
