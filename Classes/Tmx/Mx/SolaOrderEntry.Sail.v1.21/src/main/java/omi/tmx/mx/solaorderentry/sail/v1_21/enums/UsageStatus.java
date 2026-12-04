package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UsageStatus {

    /**
     * Info Current Usage Is Below The Warning Level
     */
    INFO('I', "Info Current Usage Is Below The Warning Level"),

    /**
     * Limit Usage Is At Or Above The Limit
     */
    LIMIT('L', "Limit Usage Is At Or Above The Limit"),

    /**
     * Rejection An Order Was Rejected Because Either The Limit Is Reached Or Accepting The Order Would Cause The Limit To Be Exceeded
     */
    REJECTION('R', "Rejection An Order Was Rejected Because Either The Limit Is Reached Or Accepting The Order Would Cause The Limit To Be Exceeded"),

    /**
     * Warning Current Usage Is Over The Warning Level
     */
    WARNING('W', "Warning Current Usage Is Over The Warning Level");

    private final char wire;

    private final String description;

    UsageStatus(char wire, String description) {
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
    public static Optional<UsageStatus> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(INFO);
            case 'L' -> Optional.of(LIMIT);
            case 'R' -> Optional.of(REJECTION);
            case 'W' -> Optional.of(WARNING);
            default -> Optional.empty();
        };
    }
}
