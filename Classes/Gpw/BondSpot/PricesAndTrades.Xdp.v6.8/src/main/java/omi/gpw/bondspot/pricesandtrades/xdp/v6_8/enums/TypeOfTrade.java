package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Trade related conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfTrade {

    /**
     * Trade Does Not Stem From A Cross Order
     */
    TRADE_DOES_NOT_STEM_FROM_A_CROSS_ORDER('0', "Trade Does Not Stem From A Cross Order"),

    /**
     * Trade Stems From A Cross Order
     */
    TRADE_STEMS_FROM_A_CROSS_ORDER('1', "Trade Stems From A Cross Order"),

    /**
     * Valuation Trade
     */
    VALUATION_TRADE('4', "Valuation Trade"),

    /**
     * Internalized Trade
     */
    INTERNALIZED_TRADE('5', "Internalized Trade"),

    /**
     * Internalized Cross Trade
     */
    INTERNALIZED_CROSS_TRADE('6', "Internalized Cross Trade");

    private final char wire;

    private final String description;

    TypeOfTrade(char wire, String description) {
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
    public static Optional<TypeOfTrade> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(TRADE_DOES_NOT_STEM_FROM_A_CROSS_ORDER);
            case '1' -> Optional.of(TRADE_STEMS_FROM_A_CROSS_ORDER);
            case '4' -> Optional.of(VALUATION_TRADE);
            case '5' -> Optional.of(INTERNALIZED_TRADE);
            case '6' -> Optional.of(INTERNALIZED_CROSS_TRADE);
            default -> Optional.empty();
        };
    }
}
