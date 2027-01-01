package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum LimitOrderRejectedMinQtyInstruction. Determines the behavior of a resting order with a minimum quantity.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderRejectedMinQtyInstruction {

    /**
     * Resting MinQty orders with a minQty above 0 are rejected. MinQty on an IOC order is still accepted.
     */
    NO_RESTING_MIN_QTY((byte) 0),

    /**
     * Once fewer shares remain than the MinQty, each fill must be at least the shares remaining.
     */
    REDUCE_MIN_QTY_TO_LEAVES((byte) 1),

    /**
     * Once fewer shares remain than the MinQty, the remaining shares are canceled.
     */
    CANCEL_LEAVES_BELOW_MIN_QTY((byte) 2);

    private static final LimitOrderRejectedMinQtyInstruction[] BY_WIRE = new LimitOrderRejectedMinQtyInstruction[256];

    static {
        for (LimitOrderRejectedMinQtyInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LimitOrderRejectedMinQtyInstruction(byte wire) {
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
    public static LimitOrderRejectedMinQtyInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
