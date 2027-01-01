package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_19.enums;

/**
 * 1st character: MTP Modifier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MtpModifier {

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N'),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O'),

    /**
     * Cancel Both
     */
    CANCEL_BOTH('B'),

    /**
     * Cancel Smallest
     */
    CANCEL_SMALLEST('S'),

    /**
     * Decrement larger / Cancel Smaller
     */
    DECREMENT_LARGER_CANCEL_SMALLER('D'),

    /**
     * Same as D above, but only decrement LeavesQty. Do not restate OrderQty.
     */
    DECREMENT_LARGER_CANCEL_SMALLER_LEAVES_QTY_ONLY('d');

    private static final MtpModifier[] BY_WIRE = new MtpModifier[256];

    static {
        for (MtpModifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MtpModifier(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MtpModifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
