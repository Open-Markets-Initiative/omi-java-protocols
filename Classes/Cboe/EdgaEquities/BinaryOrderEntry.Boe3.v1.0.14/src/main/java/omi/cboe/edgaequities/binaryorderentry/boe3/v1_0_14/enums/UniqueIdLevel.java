package omi.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums;

import java.util.Optional;

/**
 * 2nd character: Unique ID Level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UniqueIdLevel {

    /**
     * Prevent Match at Firm (Member) Level
     */
    FIRM('F', "Prevent Match at Firm (Member) Level"),

    /**
     * Prevent Match at MPID Level
     */
    MPID('M', "Prevent Match at MPID Level"),

    /**
     * Prevent Match at the Affiliate (Exchange Member) or Sponsored Participant Level
     */
    AFFILIATE_OR_SPONSORED_PARTICIPANT('X', "Prevent Match at the Affiliate (Exchange Member) or Sponsored Participant Level");

    private final char wire;

    private final String description;

    UniqueIdLevel(char wire, String description) {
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
    public static Optional<UniqueIdLevel> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FIRM);
            case 'M' -> Optional.of(MPID);
            case 'X' -> Optional.of(AFFILIATE_OR_SPONSORED_PARTICIPANT);
            default -> Optional.empty();
        };
    }
}
