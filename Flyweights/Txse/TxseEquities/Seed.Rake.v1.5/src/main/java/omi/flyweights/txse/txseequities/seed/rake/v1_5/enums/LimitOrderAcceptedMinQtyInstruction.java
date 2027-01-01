package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum LimitOrderAcceptedMinQtyInstruction. The MinQtyInstruction applied to the order.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderAcceptedMinQtyInstruction {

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

    private static final LimitOrderAcceptedMinQtyInstruction[] BY_WIRE = new LimitOrderAcceptedMinQtyInstruction[256];

    static {
        for (LimitOrderAcceptedMinQtyInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LimitOrderAcceptedMinQtyInstruction(byte wire) {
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
    public static LimitOrderAcceptedMinQtyInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
