package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Indicates special conditions or modifiers applicable to the trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition4 {

    /**
     * Regular Trade
     */
    REGULAR_TRADE(' ', "Regular Trade"),

    /**
     * Specified Pool Transaction
     */
    SPECIFIED_POOL_TRANSACTION('O', "Specified Pool Transaction"),

    /**
     * Stipulation Transaction
     */
    STIPULATION_TRANSACTION('N', "Stipulation Transaction"),

    /**
     * Dollar Roll Wo Stipulation
     */
    DOLLAR_ROLL_WO_STIPULATION('D', "Dollar Roll Wo Stipulation"),

    /**
     * Stipulated Dollar Roll
     */
    STIPULATED_DOLLAR_ROLL('L', "Stipulated Dollar Roll"),

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('W', "Weighted Average Price");

    private final char wire;

    private final String description;

    SaleCondition4(char wire, String description) {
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
    public static Optional<SaleCondition4> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR_TRADE);
            case 'O' -> Optional.of(SPECIFIED_POOL_TRANSACTION);
            case 'N' -> Optional.of(STIPULATION_TRANSACTION);
            case 'D' -> Optional.of(DOLLAR_ROLL_WO_STIPULATION);
            case 'L' -> Optional.of(STIPULATED_DOLLAR_ROLL);
            case 'W' -> Optional.of(WEIGHTED_AVERAGE_PRICE);
            default -> Optional.empty();
        };
    }
}
