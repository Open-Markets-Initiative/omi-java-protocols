package omi.nyse.arcaequities.arcabook.pillar.v2_1.enums;

import java.util.Optional;

/**
 * Delete Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeleteReasonCode {

    /**
     * Delete Reason
     */
    USER_CANCEL((short) 1, "Delete Reason"),

    /**
     * Delete Reason
     */
    MODIFY_TAKEN_OFF_BOOK_ORDER_ID_MAY_ADD_AGAIN((short) 2, "Delete Reason"),

    /**
     * Delete Reason
     */
    DELETE_FILLED((short) 3, "Delete Reason"),

    /**
     * Delete Reason
     */
    DEFAULT((short) 0, "Delete Reason");

    private final short wire;

    private final String description;

    DeleteReasonCode(short wire, String description) {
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
    public static Optional<DeleteReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(USER_CANCEL);
            case 2 -> Optional.of(MODIFY_TAKEN_OFF_BOOK_ORDER_ID_MAY_ADD_AGAIN);
            case 3 -> Optional.of(DELETE_FILLED);
            case 0 -> Optional.of(DEFAULT);
            default -> Optional.empty();
        };
    }
}
