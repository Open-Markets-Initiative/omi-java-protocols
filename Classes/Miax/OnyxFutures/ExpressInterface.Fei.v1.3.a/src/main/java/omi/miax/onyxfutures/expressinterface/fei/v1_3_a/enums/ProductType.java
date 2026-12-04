package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Product Type:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductType {

    /**
     * Outright Futures
     */
    OUTRIGHT_FUTURES('O', "Outright Futures"),

    /**
     * Standard Calendar Spread
     */
    STANDARD_CALENDAR_SPREAD('S', "Standard Calendar Spread"),

    /**
     * Equity Calendar Spread
     */
    EQUITY_CALENDAR_SPREAD('E', "Equity Calendar Spread"),

    /**
     * Butterfly Spread
     */
    BUTTERFLY_SPREAD('B', "Butterfly Spread"),

    /**
     * Cross Product Spread
     */
    CROSS_PRODUCT_SPREAD('C', "Cross Product Spread");

    private final char wire;

    private final String description;

    ProductType(char wire, String description) {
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
    public static Optional<ProductType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OUTRIGHT_FUTURES);
            case 'S' -> Optional.of(STANDARD_CALENDAR_SPREAD);
            case 'E' -> Optional.of(EQUITY_CALENDAR_SPREAD);
            case 'B' -> Optional.of(BUTTERFLY_SPREAD);
            case 'C' -> Optional.of(CROSS_PRODUCT_SPREAD);
            default -> Optional.empty();
        };
    }
}
