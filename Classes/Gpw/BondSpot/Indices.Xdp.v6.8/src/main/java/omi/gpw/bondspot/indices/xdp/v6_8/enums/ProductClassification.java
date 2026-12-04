package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Information product classification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductClassification {

    /**
     * Wse Index From The Main Market
     */
    WSE_INDEX_FROM_THE_MAIN_MARKET('W', "Wse Index From The Main Market"),

    /**
     * External Index
     */
    EXTERNAL_INDEX('Z', "External Index"),

    /**
     * Another Wse Information Product
     */
    ANOTHER_WSE_INFORMATION_PRODUCT('V', "Another Wse Information Product"),

    /**
     * Wse Strategy Dividend Point Index
     */
    WSE_STRATEGY_DIVIDEND_POINT_INDEX('M', "Wse Strategy Dividend Point Index"),

    /**
     * Wse Strategy Index Of Short Type
     */
    WSE_STRATEGY_INDEX_OF_SHORT_TYPE('S', "Wse Strategy Index Of Short Type"),

    /**
     * Wse Strategy Index Of Leverage Type
     */
    WSE_STRATEGY_INDEX_OF_LEVERAGE_TYPE('L', "Wse Strategy Index Of Leverage Type");

    private final char wire;

    private final String description;

    ProductClassification(char wire, String description) {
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
    public static Optional<ProductClassification> fromWire(char wire) {
        return switch (wire) {
            case 'W' -> Optional.of(WSE_INDEX_FROM_THE_MAIN_MARKET);
            case 'Z' -> Optional.of(EXTERNAL_INDEX);
            case 'V' -> Optional.of(ANOTHER_WSE_INFORMATION_PRODUCT);
            case 'M' -> Optional.of(WSE_STRATEGY_DIVIDEND_POINT_INDEX);
            case 'S' -> Optional.of(WSE_STRATEGY_INDEX_OF_SHORT_TYPE);
            case 'L' -> Optional.of(WSE_STRATEGY_INDEX_OF_LEVERAGE_TYPE);
            default -> Optional.empty();
        };
    }
}
