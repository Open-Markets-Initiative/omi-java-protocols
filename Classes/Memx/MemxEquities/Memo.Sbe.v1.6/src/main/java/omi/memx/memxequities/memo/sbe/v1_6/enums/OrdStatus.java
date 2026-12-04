package omi.memx.memxequities.memo.sbe.v1_6.enums;

import java.util.Optional;

/**
 * The status of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW((short) 1, "New"),

    /**
     * PartialFilled
     */
    PARTIAL_FILLED((short) 2, "PartialFilled"),

    /**
     * Filled
     */
    FILLED((short) 3, "Filled"),

    /**
     * Canceled
     */
    CANCELED((short) 4, "Canceled"),

    /**
     * PendingCancel
     */
    PENDING_CANCEL((short) 5, "PendingCancel"),

    /**
     * Rejected
     */
    REJECTED((short) 6, "Rejected"),

    /**
     * PendingNew
     */
    PENDING_NEW((short) 7, "PendingNew"),

    /**
     * PendingReplace
     */
    PENDING_REPLACE((short) 8, "PendingReplace"),

    /**
     * Expired
     */
    EXPIRED((short) 9, "Expired"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    OrdStatus(short wire, String description) {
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
    public static Optional<OrdStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW);
            case 2 -> Optional.of(PARTIAL_FILLED);
            case 3 -> Optional.of(FILLED);
            case 4 -> Optional.of(CANCELED);
            case 5 -> Optional.of(PENDING_CANCEL);
            case 6 -> Optional.of(REJECTED);
            case 7 -> Optional.of(PENDING_NEW);
            case 8 -> Optional.of(PENDING_REPLACE);
            case 9 -> Optional.of(EXPIRED);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
