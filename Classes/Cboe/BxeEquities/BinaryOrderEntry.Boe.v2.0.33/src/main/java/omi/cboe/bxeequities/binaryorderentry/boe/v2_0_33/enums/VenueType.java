package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_33.enums;

import java.util.Optional;

/**
 * Defines the VenueType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum VenueType {

    /**
     * OffBook
     */
    OFF_BOOK('O', "OffBook");

    private final char wire;

    private final String description;

    VenueType(char wire, String description) {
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
    public static Optional<VenueType> fromWire(char wire) {
        return wire == 'O' ? Optional.of(OFF_BOOK) : Optional.empty();
    }
}
