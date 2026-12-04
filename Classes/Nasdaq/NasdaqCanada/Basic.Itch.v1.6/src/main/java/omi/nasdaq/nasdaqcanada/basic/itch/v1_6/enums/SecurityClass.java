package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Indicates the primary listing market for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityClass {

    /**
     * The TMX Senior Market (TSX)
     */
    THE_TMX_SENIOR_MARKET('T', "The TMX Senior Market (TSX)"),

    /**
     * The Canadian Securities Exchange
     */
    THE_CANADIAN_SECURITIES_EXCHANGE('C', "The Canadian Securities Exchange"),

    /**
     * The TMX Venture Market
     */
    THE_TMX_VENTURE_MARKET('V', "The TMX Venture Market"),

    /**
     * The NEO Exchange
     */
    THE_NEO_EXCHANGE('N', "The NEO Exchange");

    private final char wire;

    private final String description;

    SecurityClass(char wire, String description) {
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
    public static Optional<SecurityClass> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(THE_TMX_SENIOR_MARKET);
            case 'C' -> Optional.of(THE_CANADIAN_SECURITIES_EXCHANGE);
            case 'V' -> Optional.of(THE_TMX_VENTURE_MARKET);
            case 'N' -> Optional.of(THE_NEO_EXCHANGE);
            default -> Optional.empty();
        };
    }
}
