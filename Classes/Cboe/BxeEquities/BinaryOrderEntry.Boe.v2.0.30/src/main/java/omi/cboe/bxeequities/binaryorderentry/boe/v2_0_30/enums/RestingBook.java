package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_30.enums;

import java.util.Optional;

/**
 * 4th character: the resting book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestingBook {

    /**
     * Rest on Bats Integrated Book (default)
     */
    REST_ON_BATS_INTEGRATED_BOOK('I', "Rest on Bats Integrated Book (default)"),

    /**
     * Rest on Bats Dark Book
     */
    REST_ON_BATS_DARK_BOOK('D', "Rest on Bats Dark Book");

    private final char wire;

    private final String description;

    RestingBook(char wire, String description) {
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
    public static Optional<RestingBook> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(REST_ON_BATS_INTEGRATED_BOOK);
            case 'D' -> Optional.of(REST_ON_BATS_DARK_BOOK);
            default -> Optional.empty();
        };
    }
}
