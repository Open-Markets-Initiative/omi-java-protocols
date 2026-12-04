package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * This alphanumeric field indicates the current status for the Market Participant position for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketParticipantStatus {

    /**
     * Active
     */
    ACTIVE('A', "Active"),

    /**
     * Deleted
     */
    DELETED('D', "Deleted"),

    /**
     * Excused
     */
    EXCUSED('E', "Excused"),

    /**
     * Withdrawn
     */
    WITHDRAWN('W', "Withdrawn"),

    /**
     * Suspended
     */
    SUSPENDED('S', "Suspended");

    private final char wire;

    private final String description;

    MarketParticipantStatus(char wire, String description) {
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
    public static Optional<MarketParticipantStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'D' -> Optional.of(DELETED);
            case 'E' -> Optional.of(EXCUSED);
            case 'W' -> Optional.of(WITHDRAWN);
            case 'S' -> Optional.of(SUSPENDED);
            default -> Optional.empty();
        };
    }
}
