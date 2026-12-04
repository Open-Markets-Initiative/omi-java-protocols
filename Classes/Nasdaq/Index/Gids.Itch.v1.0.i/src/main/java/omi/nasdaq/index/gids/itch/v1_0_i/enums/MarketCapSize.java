package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCapSize {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' ', "Not Specified"),

    /**
     * All
     */
    ALL('A', "All"),

    /**
     * Large
     */
    LARGE('L', "Large"),

    /**
     * Mid
     */
    MID('M', "Mid"),

    /**
     * Small
     */
    SMALL('S', "Small"),

    /**
     * Large And Mid
     */
    LARGE_AND_MID('X', "Large And Mid"),

    /**
     * Mid And Small
     */
    MID_AND_SMALL('Y', "Mid And Small");

    private final char wire;

    private final String description;

    MarketCapSize(char wire, String description) {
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
    public static Optional<MarketCapSize> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_SPECIFIED);
            case 'A' -> Optional.of(ALL);
            case 'L' -> Optional.of(LARGE);
            case 'M' -> Optional.of(MID);
            case 'S' -> Optional.of(SMALL);
            case 'X' -> Optional.of(LARGE_AND_MID);
            case 'Y' -> Optional.of(MID_AND_SMALL);
            default -> Optional.empty();
        };
    }
}
