package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * LiquidityType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * Quoter
     */
    QUOTE('E', "Quoter"),

    /**
     * Internal liquidity
     */
    INTERNAL('I', "Internal liquidity"),

    /**
     * LiquidityType
     */
    NO_VALUE('0', "LiquidityType");

    private final char wire;

    private final String description;

    LiquidityType(char wire, String description) {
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
    public static Optional<LiquidityType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(QUOTE);
            case 'I' -> Optional.of(INTERNAL);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
