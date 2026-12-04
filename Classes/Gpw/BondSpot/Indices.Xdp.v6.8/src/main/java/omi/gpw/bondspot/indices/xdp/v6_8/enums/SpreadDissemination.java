package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Spread dissemination marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpreadDissemination {

    /**
     * Spread Indicators Are Published
     */
    SPREAD_INDICATORS_ARE_PUBLISHED('Y', "Spread Indicators Are Published"),

    /**
     * Spread Indicators Are Not Published
     */
    SPREAD_INDICATORS_ARE_NOT_PUBLISHED('N', "Spread Indicators Are Not Published");

    private final char wire;

    private final String description;

    SpreadDissemination(char wire, String description) {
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
    public static Optional<SpreadDissemination> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(SPREAD_INDICATORS_ARE_PUBLISHED);
            case 'N' -> Optional.of(SPREAD_INDICATORS_ARE_NOT_PUBLISHED);
            default -> Optional.empty();
        };
    }
}
