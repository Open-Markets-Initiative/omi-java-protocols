package omi.blueoceanats.blueequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * The status of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW('0', "New"),

    /**
     * PartialFilled
     */
    PARTIAL_FILLED('1', "PartialFilled"),

    /**
     * Filled
     */
    FILLED('2', "Filled"),

    /**
     * Canceled
     */
    CANCELED('4', "Canceled"),

    /**
     * PendingCancel
     */
    PENDING_CANCEL('6', "PendingCancel"),

    /**
     * Rejected
     */
    REJECTED('8', "Rejected"),

    /**
     * PendingNew
     */
    PENDING_NEW('A', "PendingNew"),

    /**
     * PendingReplace
     */
    PENDING_REPLACE('E', "PendingReplace"),

    /**
     * Expired
     */
    EXPIRED('C', "Expired");

    private final char wire;

    private final String description;

    OrdStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<OrdStatus> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW);
            case '1' -> Optional.of(PARTIAL_FILLED);
            case '2' -> Optional.of(FILLED);
            case '4' -> Optional.of(CANCELED);
            case '6' -> Optional.of(PENDING_CANCEL);
            case '8' -> Optional.of(REJECTED);
            case 'A' -> Optional.of(PENDING_NEW);
            case 'E' -> Optional.of(PENDING_REPLACE);
            case 'C' -> Optional.of(EXPIRED);
            default -> Optional.empty();
        };
    }
}
