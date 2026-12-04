package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Describes a second sale condition that is applicable to the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition4 {

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('W', "Weighted Average Price"),

    /**
     * Portfolio Trade
     */
    PORTFOLIO_TRADE('P', "Portfolio Trade"),

    /**
     * No Second Modifier Applicable
     */
    NO_SECOND_MODIFIER_APPLICABLE(' ', "No Second Modifier Applicable");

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
            case 'W' -> Optional.of(WEIGHTED_AVERAGE_PRICE);
            case 'P' -> Optional.of(PORTFOLIO_TRADE);
            case ' ' -> Optional.of(NO_SECOND_MODIFIER_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
