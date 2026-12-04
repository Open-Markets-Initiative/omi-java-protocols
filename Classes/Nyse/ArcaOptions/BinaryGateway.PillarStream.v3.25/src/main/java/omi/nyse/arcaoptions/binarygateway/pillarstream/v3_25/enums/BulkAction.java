package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Specifies cancel, block and cancel, or unblock action
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BulkAction {

    /**
     * No bulk action specified
     */
    NOT_APPLICABLE((short) 0, "No bulk action specified"),

    /**
     * Cancel single-leg orders only
     */
    CANCEL_SINGLE_LEG_ONLY((short) 1, "Cancel single-leg orders only"),

    /**
     * Cancel complex orders only
     */
    CANCEL_COMPLEX_ONLY((short) 2, "Cancel complex orders only"),

    /**
     * Cancel both single-leg and complex orders
     */
    CANCEL_SINGLE_AND_COMPLEX((short) 3, "Cancel both single-leg and complex orders"),

    /**
     * Block future quotes and cancel existing ones (Market Maker sessions only)
     */
    BLOCK_AND_CANCEL((short) 4, "Block future quotes and cancel existing ones (Market Maker sessions only)"),

    /**
     * Unblock previously blocked quotes (Market Maker sessions only)
     */
    UNBLOCK((short) 5, "Unblock previously blocked quotes (Market Maker sessions only)");

    private final short wire;

    private final String description;

    BulkAction(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<BulkAction> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(CANCEL_SINGLE_LEG_ONLY);
            case 2 -> Optional.of(CANCEL_COMPLEX_ONLY);
            case 3 -> Optional.of(CANCEL_SINGLE_AND_COMPLEX);
            case 4 -> Optional.of(BLOCK_AND_CANCEL);
            case 5 -> Optional.of(UNBLOCK);
            default -> Optional.empty();
        };
    }
}
