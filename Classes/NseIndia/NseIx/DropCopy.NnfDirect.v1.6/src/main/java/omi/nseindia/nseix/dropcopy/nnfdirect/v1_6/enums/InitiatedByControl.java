package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

import java.util.Optional;

/**
 * Y or N, whether the approval was initiated by Control; the host sends N
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatedByControl {

    /**
     * Yes
     */
    YES('Y', "Yes"),

    /**
     * No
     */
    NO('N', "No");

    private final char wire;

    private final String description;

    InitiatedByControl(char wire, String description) {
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
    public static Optional<InitiatedByControl> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
