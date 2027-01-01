package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Clearing status of the trading member
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingStatus {

    /**
     * Active
     */
    ACTIVE('A', "Active"),

    /**
     * Suspended
     */
    SUSPENDED('S', "Suspended"),

    /**
     * Deactivated
     */
    DEACTIVATED('D', "Deactivated"),

    /**
     * Voluntary Close Out
     */
    VOLUNTARY_CLOSE_OUT('V', "Voluntary Close Out");

    private final char wire;

    private final String description;

    ClearingStatus(char wire, String description) {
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
    public static Optional<ClearingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'S' -> Optional.of(SUSPENDED);
            case 'D' -> Optional.of(DEACTIVATED);
            case 'V' -> Optional.of(VOLUNTARY_CLOSE_OUT);
            default -> Optional.empty();
        };
    }
}
