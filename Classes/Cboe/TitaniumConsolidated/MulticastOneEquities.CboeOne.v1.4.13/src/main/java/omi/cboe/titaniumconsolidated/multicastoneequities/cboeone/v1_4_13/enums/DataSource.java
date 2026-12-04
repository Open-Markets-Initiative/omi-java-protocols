package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums;

import java.util.Optional;

/**
 * Data source indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DataSource {

    /**
     * Cta
     */
    CTA('C', "Cta"),

    /**
     * Utp
     */
    UTP('U', "Utp"),

    /**
     * Indicative Value
     */
    INDICATIVE_VALUE('i', "Indicative Value"),

    /**
     * Calculated Value From Tmx Ip
     */
    CALCULATED_VALUE_FROM_TMX_IP('c', "Calculated Value From Tmx Ip");

    private final char wire;

    private final String description;

    DataSource(char wire, String description) {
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
    public static Optional<DataSource> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CTA);
            case 'U' -> Optional.of(UTP);
            case 'i' -> Optional.of(INDICATIVE_VALUE);
            case 'c' -> Optional.of(CALCULATED_VALUE_FROM_TMX_IP);
            default -> Optional.empty();
        };
    }
}
