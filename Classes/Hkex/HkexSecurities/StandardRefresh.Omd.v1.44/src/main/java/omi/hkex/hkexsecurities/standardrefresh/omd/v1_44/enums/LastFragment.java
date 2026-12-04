package omi.hkex.hkexsecurities.standardrefresh.omd.v1_44.enums;

import java.util.Optional;

/**
 * Indicates whether this message is the last in a sequence of messages.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastFragment {

    /**
     * Complete
     */
    COMPLETE('Y', "Complete"),

    /**
     * Not Complete
     */
    NOT_COMPLETE('N', "Not Complete");

    private final char wire;

    private final String description;

    LastFragment(char wire, String description) {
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
    public static Optional<LastFragment> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(COMPLETE);
            case 'N' -> Optional.of(NOT_COMPLETE);
            default -> Optional.empty();
        };
    }
}
