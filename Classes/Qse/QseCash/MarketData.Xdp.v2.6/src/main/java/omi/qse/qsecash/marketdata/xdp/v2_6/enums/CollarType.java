package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Defines the type of collars: D Dynamic collars S Static thresholds
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CollarType {

    /**
     * Dynamic Collars
     */
    DYNAMIC_COLLARS('D', "Dynamic Collars"),

    /**
     * Static Thresholds
     */
    STATIC_THRESHOLDS('S', "Static Thresholds");

    private final char wire;

    private final String description;

    CollarType(char wire, String description) {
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
    public static Optional<CollarType> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DYNAMIC_COLLARS);
            case 'S' -> Optional.of(STATIC_THRESHOLDS);
            default -> Optional.empty();
        };
    }
}
