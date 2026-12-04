package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Underlying Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Etf
     */
    ETF('F', "Etf"),

    /**
     * Index
     */
    INDEX('I', "Index"),

    /**
     * Equity
     */
    EQUITY('E', "Equity");

    private final char wire;

    private final String description;

    UnderlyingType(char wire, String description) {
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
    public static Optional<UnderlyingType> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(ETF);
            case 'I' -> Optional.of(INDEX);
            case 'E' -> Optional.of(EQUITY);
            default -> Optional.empty();
        };
    }
}
