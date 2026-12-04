package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisseminationFlag {

    /**
     * Index Detail messages are being disseminated
     */
    DISSEMINATED('Y', "Index Detail messages are being disseminated"),

    /**
     * Index Detail messages are not being disseminated
     */
    NOT_DISSEMINATED('N', "Index Detail messages are not being disseminated");

    private final char wire;

    private final String description;

    DisseminationFlag(char wire, String description) {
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
    public static Optional<DisseminationFlag> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(DISSEMINATED);
            case 'N' -> Optional.of(NOT_DISSEMINATED);
            default -> Optional.empty();
        };
    }
}
