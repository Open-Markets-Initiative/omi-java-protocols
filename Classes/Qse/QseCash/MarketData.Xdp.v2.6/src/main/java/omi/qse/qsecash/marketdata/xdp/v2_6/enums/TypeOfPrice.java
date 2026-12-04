package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Trade Cancellation
     */
    TRADE_CANCELLATION(0, "Trade Cancellation"),

    /**
     * Ask Price
     */
    ASK_PRICE(2, "Ask Price"),

    /**
     * Bid Price
     */
    BID_PRICE(3, "Bid Price"),

    /**
     * First Traded Price One Quotation Only
     */
    FIRST_TRADED_PRICE_ONE_QUOTATION_ONLY(4, "First Traded Price One Quotation Only"),

    /**
     * Market Imbalance Ask Price
     */
    MARKET_IMBALANCE_ASK_PRICE(5, "Market Imbalance Ask Price"),

    /**
     * Market Imbalance Bid Price
     */
    MARKET_IMBALANCE_BID_PRICE(6, "Market Imbalance Bid Price"),

    /**
     * Change Of First Price
     */
    CHANGE_OF_FIRST_PRICE(30, "Change Of First Price"),

    /**
     * New High Price
     */
    NEW_HIGH_PRICE(31, "New High Price"),

    /**
     * New Low Price
     */
    NEW_LOW_PRICE(32, "New Low Price"),

    /**
     * New Last Price
     */
    NEW_LAST_PRICE(33, "New Last Price"),

    /**
     * New Previous Days Closing Price
     */
    NEW_PREVIOUS_DAYS_CLOSING_PRICE(34, "New Previous Days Closing Price"),

    /**
     * Warrant Opening Indicative Value
     */
    WARRANT_OPENING_INDICATIVE_VALUE(41, "Warrant Opening Indicative Value"),

    /**
     * Warrant Closing Indicative Value
     */
    WARRANT_CLOSING_INDICATIVE_VALUE(42, "Warrant Closing Indicative Value"),

    /**
     * Indicative Price
     */
    INDICATIVE_PRICE(51, "Indicative Price");

    private final int wire;

    private final String description;

    TypeOfPrice(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<TypeOfPrice> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(TRADE_CANCELLATION);
            case 2 -> Optional.of(ASK_PRICE);
            case 3 -> Optional.of(BID_PRICE);
            case 4 -> Optional.of(FIRST_TRADED_PRICE_ONE_QUOTATION_ONLY);
            case 5 -> Optional.of(MARKET_IMBALANCE_ASK_PRICE);
            case 6 -> Optional.of(MARKET_IMBALANCE_BID_PRICE);
            case 30 -> Optional.of(CHANGE_OF_FIRST_PRICE);
            case 31 -> Optional.of(NEW_HIGH_PRICE);
            case 32 -> Optional.of(NEW_LOW_PRICE);
            case 33 -> Optional.of(NEW_LAST_PRICE);
            case 34 -> Optional.of(NEW_PREVIOUS_DAYS_CLOSING_PRICE);
            case 41 -> Optional.of(WARRANT_OPENING_INDICATIVE_VALUE);
            case 42 -> Optional.of(WARRANT_CLOSING_INDICATIVE_VALUE);
            case 51 -> Optional.of(INDICATIVE_PRICE);
            default -> Optional.empty();
        };
    }
}
