package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Closing price of underlying asset 2: A price with calculation 3: No final settlement price 4: Special Quotation(SQ) 5: Closing price of underlying asset on a recent day (limited to equities) 6: Adj.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastSettlementPriceTypeCode {

    /**
     * Closing Price Of Underlying Asset
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET('1', "Closing Price Of Underlying Asset"),

    /**
     * A Price With Calculation
     */
    A_PRICE_WITH_CALCULATION('2', "A Price With Calculation"),

    /**
     * No Final Settlement Price
     */
    NO_FINAL_SETTLEMENT_PRICE('3', "No Final Settlement Price"),

    /**
     * Special Quotation(SQ)
     */
    SPECIAL_QUOTATION('4', "Special Quotation(SQ)"),

    /**
     * Closing price of underlying asset on a recent day (limited to equities)
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY('5', "Closing price of underlying asset on a recent day (limited to equities)"),

    /**
     * Adjusted closing price of underlying asset on a recent day (limited to equities)
     */
    ADJUSTED_CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY('6', "Adjusted closing price of underlying asset on a recent day (limited to equities)");

    private final char wire;

    private final String description;

    LastSettlementPriceTypeCode(char wire, String description) {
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
    public static Optional<LastSettlementPriceTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CLOSING_PRICE_OF_UNDERLYING_ASSET);
            case '2' -> Optional.of(A_PRICE_WITH_CALCULATION);
            case '3' -> Optional.of(NO_FINAL_SETTLEMENT_PRICE);
            case '4' -> Optional.of(SPECIAL_QUOTATION);
            case '5' -> Optional.of(CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY);
            case '6' -> Optional.of(ADJUSTED_CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY);
            default -> Optional.empty();
        };
    }
}
