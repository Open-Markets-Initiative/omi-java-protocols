package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * AllocCancReplaceReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum AllocCancReplaceReason {

    /**
     * ChangeInUnderlyingOrderDetails
     */
    CHANGE_IN_UNDERLYING_ORDER_DETAILS(2, "ChangeInUnderlyingOrderDetails"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue"),

    /**
     * AllocCancReplaceReason
     */
    NO_VALUE(65535, "AllocCancReplaceReason");

    private final int wire;

    private final String description;

    AllocCancReplaceReason(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<AllocCancReplaceReason> fromWire(int wire) {
        return switch (wire) {
            case 2 -> Optional.of(CHANGE_IN_UNDERLYING_ORDER_DETAILS);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
