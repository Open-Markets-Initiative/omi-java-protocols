package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_6_a.enums;

import java.util.Optional;

/**
 * Contra Liquidity Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraLiquidityType {

    /**
     * Order
     */
    ORDER('O', "Order"),

    /**
     * Quote
     */
    QUOTE('Q', "Quote"),

    /**
     * E Quote
     */
    E_QUOTE('E', "E Quote"),

    /**
     * Complex Order
     */
    COMPLEX_ORDER('C', "Complex Order"),

    /**
     * Complex E Quote
     */
    COMPLEX_E_QUOTE('D', "Complex E Quote"),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable, eg: Manual Trade)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = N/A (Not Applicable, eg: Manual Trade)"),

    /**
     * ‘*’ (asterisk) = downgraded from older version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded from older version");

    private final char wire;

    private final String description;

    ContraLiquidityType(char wire, String description) {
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
    public static Optional<ContraLiquidityType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(ORDER);
            case 'Q' -> Optional.of(QUOTE);
            case 'E' -> Optional.of(E_QUOTE);
            case 'C' -> Optional.of(COMPLEX_ORDER);
            case 'D' -> Optional.of(COMPLEX_E_QUOTE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
