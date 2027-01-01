package omi.txse.txseequities.seed.rake.v1_5.enums;

import java.util.Optional;

/**
 * Enum LimitOrderRejectedMinQtyInstruction. Determines the behavior of a resting order with a minimum quantity.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderRejectedMinQtyInstruction {

    /**
     * Resting MinQty orders with a minQty above 0 are rejected. MinQty on an IOC order is still accepted.
     */
    NO_RESTING_MIN_QTY((byte) 0, "Resting MinQty orders with a minQty above 0 are rejected. MinQty on an IOC order is still accepted."),

    /**
     * Once fewer shares remain than the MinQty, each fill must be at least the shares remaining.
     */
    REDUCE_MIN_QTY_TO_LEAVES((byte) 1, "Once fewer shares remain than the MinQty, each fill must be at least the shares remaining."),

    /**
     * Once fewer shares remain than the MinQty, the remaining shares are canceled.
     */
    CANCEL_LEAVES_BELOW_MIN_QTY((byte) 2, "Once fewer shares remain than the MinQty, the remaining shares are canceled.");

    private final byte wire;

    private final String description;

    LimitOrderRejectedMinQtyInstruction(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<LimitOrderRejectedMinQtyInstruction> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_RESTING_MIN_QTY);
            case 1 -> Optional.of(REDUCE_MIN_QTY_TO_LEAVES);
            case 2 -> Optional.of(CANCEL_LEAVES_BELOW_MIN_QTY);
            default -> Optional.empty();
        };
    }
}
