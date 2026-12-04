package omi.ltse.ltseequities.memoirlastsale.sbe.v2_0_a.enums;

import java.util.Optional;

/**
 * CorrectedSaleCondition2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectedSaleCondition2 {

    /**
     * IntermarketSweep
     */
    INTERMARKET_SWEEP('F', "IntermarketSweep"),

    /**
     * MarketCenterOpeningTrade
     */
    MARKET_CENTER_OPENING_TRADE('O', "MarketCenterOpeningTrade"),

    /**
     * MarketCenterReopeningTrade
     */
    MARKET_CENTER_REOPENING_TRADE('5', "MarketCenterReopeningTrade"),

    /**
     * MarketCenterClosingTrade
     */
    MARKET_CENTER_CLOSING_TRADE('6', "MarketCenterClosingTrade"),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' ', "NotApplicable");

    private final char wire;

    private final String description;

    CorrectedSaleCondition2(char wire, String description) {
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
    public static Optional<CorrectedSaleCondition2> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(INTERMARKET_SWEEP);
            case 'O' -> Optional.of(MARKET_CENTER_OPENING_TRADE);
            case '5' -> Optional.of(MARKET_CENTER_REOPENING_TRADE);
            case '6' -> Optional.of(MARKET_CENTER_CLOSING_TRADE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
