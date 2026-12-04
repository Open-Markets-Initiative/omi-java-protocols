package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Product ID format, 1 for a numeric and 2 for a text product ID.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolType {

    /**
     * Numeric Product Id
     */
    NUMERIC_PRODUCT_ID((short) 1, "Numeric Product Id"),

    /**
     * Text Product Id
     */
    TEXT_PRODUCT_ID((short) 2, "Text Product Id"),

    /**
     * Numeric Product Id Long Format
     */
    NUMERIC_PRODUCT_ID_LONG_FORMAT((short) 3, "Numeric Product Id Long Format"),

    /**
     * Text Product Id Long Format
     */
    TEXT_PRODUCT_ID_LONG_FORMAT((short) 4, "Text Product Id Long Format");

    private final short wire;

    private final String description;

    SymbolType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<SymbolType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NUMERIC_PRODUCT_ID);
            case 2 -> Optional.of(TEXT_PRODUCT_ID);
            case 3 -> Optional.of(NUMERIC_PRODUCT_ID_LONG_FORMAT);
            case 4 -> Optional.of(TEXT_PRODUCT_ID_LONG_FORMAT);
            default -> Optional.empty();
        };
    }
}
