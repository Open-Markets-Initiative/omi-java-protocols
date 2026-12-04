package omi.euronext.optiq.marketdatagateway.sbe.v4_13.enums;

import java.util.Optional;

/**
 * underlyingType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Commodity
     */
    COMMODITY('C', "Commodity"),

    /**
     * Future
     */
    FUTURE('F', "Future"),

    /**
     * Index
     */
    INDEX('I', "Index"),

    /**
     * Stock
     */
    STOCK('S', "Stock"),

    /**
     * Exchange_Rate
     */
    EXCHANGE_RATE('X', "Exchange_Rate");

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
            case 'C' -> Optional.of(COMMODITY);
            case 'F' -> Optional.of(FUTURE);
            case 'I' -> Optional.of(INDEX);
            case 'S' -> Optional.of(STOCK);
            case 'X' -> Optional.of(EXCHANGE_RATE);
            default -> Optional.empty();
        };
    }
}
