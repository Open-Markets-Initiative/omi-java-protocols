package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum LimitOrderSelfMatchInstruction. Determines the behavior when orders from the same entity would match.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderSelfMatchInstruction {

    /**
     * Self-match prevention is disabled.
     */
    NO_SELF_MATCH_PREVENTION((byte) 0),

    /**
     * Cancels the incoming order.
     */
    CANCEL_NEWEST((byte) 1),

    /**
     * Cancels the resting order.
     */
    CANCEL_OLDEST((byte) 2),

    /**
     * Cancels both orders entirely regardless of size.
     */
    CANCEL_BOTH((byte) 3),

    /**
     * If orders are equal size: cancels both. If different sizes: cancels the smaller order, keeps the larger one.
     */
    CANCEL_SMALLEST((byte) 4),

    /**
     * If orders are equal size: cancels both. If different sizes: cancels the overlapping portion, keeps the remainder of the larger order.
     */
    DECREMENT_AND_CANCEL((byte) 5);

    private static final LimitOrderSelfMatchInstruction[] BY_WIRE = new LimitOrderSelfMatchInstruction[256];

    static {
        for (LimitOrderSelfMatchInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LimitOrderSelfMatchInstruction(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LimitOrderSelfMatchInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
