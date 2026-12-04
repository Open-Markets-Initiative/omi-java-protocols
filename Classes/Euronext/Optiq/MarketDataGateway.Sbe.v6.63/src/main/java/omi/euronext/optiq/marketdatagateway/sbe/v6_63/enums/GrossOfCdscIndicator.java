package omi.euronext.optiq.marketdatagateway.sbe.v6_63.enums;

import java.util.Optional;

/**
 * grossOfCDSCIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GrossOfCdscIndicator {

    /**
     * No
     */
    NO('N', "No"),

    /**
     * Yes
     */
    YES('Y', "Yes"),

    /**
     * grossOfCDSCIndicator
     */
    NO_VALUE('0', "grossOfCDSCIndicator");

    private final char wire;

    private final String description;

    GrossOfCdscIndicator(char wire, String description) {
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
    public static Optional<GrossOfCdscIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NO);
            case 'Y' -> Optional.of(YES);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
