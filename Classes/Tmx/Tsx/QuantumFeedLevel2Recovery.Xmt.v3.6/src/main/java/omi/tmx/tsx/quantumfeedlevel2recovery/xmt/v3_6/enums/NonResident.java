package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums;

import java.util.Optional;

/**
 * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NonResident {

    /**
     * Participant Is Not A Canadian Resident
     */
    YES('Y', "Participant Is Not A Canadian Resident"),

    /**
     * Participant Is A Canadian Resident
     */
    NO('N', "Participant Is A Canadian Resident");

    private final char wire;

    private final String description;

    NonResident(char wire, String description) {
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
    public static Optional<NonResident> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
