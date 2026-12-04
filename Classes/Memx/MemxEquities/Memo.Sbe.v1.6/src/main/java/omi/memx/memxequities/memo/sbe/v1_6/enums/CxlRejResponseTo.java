package omi.memx.memxequities.memo.sbe.v1_6.enums;

import java.util.Optional;

/**
 * Identifies the request that this cancel reject is responding to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejResponseTo {

    /**
     * OrderCancelRequest
     */
    ORDER_CANCEL_REQUEST((short) 1, "OrderCancelRequest"),

    /**
     * OrderCancelReplaceRequest
     */
    ORDER_CANCEL_REPLACE_REQUEST((short) 2, "OrderCancelReplaceRequest"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    CxlRejResponseTo(short wire, String description) {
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
    public static Optional<CxlRejResponseTo> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ORDER_CANCEL_REQUEST);
            case 2 -> Optional.of(ORDER_CANCEL_REPLACE_REQUEST);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
