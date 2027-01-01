package omi.cboe.cxeequities.binaryorderentry.boe3.v1_3.enums;

import java.util.Optional;

/**
 * 2nd character: Unique ID Level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UniqueIdLevel {

    /**
     * Do Not Prevent Match
     */
    DO_NOT_PREVENT_MATCH('N', "Do Not Prevent Match"),

    /**
     * Prevent Match at Participant Level
     */
    PARTICIPANT('F', "Prevent Match at Participant Level"),

    /**
     * Prevent Match at Trading Firm Level
     */
    TRADING_FIRM('M', "Prevent Match at Trading Firm Level"),

    /**
     * Prevent Match at Port Owner Level
     */
    PORT_OWNER('P', "Prevent Match at Port Owner Level");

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
            case 'N' -> Optional.of(DO_NOT_PREVENT_MATCH);
            case 'F' -> Optional.of(PARTICIPANT);
            case 'M' -> Optional.of(TRADING_FIRM);
            case 'P' -> Optional.of(PORT_OWNER);
            default -> Optional.empty();
        };
    }
}
