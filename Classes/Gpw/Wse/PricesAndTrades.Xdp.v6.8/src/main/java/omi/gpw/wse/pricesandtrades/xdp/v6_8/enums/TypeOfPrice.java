package omi.gpw.wse.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Bid Price
     */
    BID_PRICE(2, "Bid Price"),

    /**
     * Ask Price
     */
    ASK_PRICE(3, "Ask Price"),

    /**
     * First Traded Price Of The Day
     */
    FIRST_TRADED_PRICE_OF_THE_DAY(30, "First Traded Price Of The Day"),

    /**
     * New Last Price
     */
    NEW_LAST_PRICE(33, "New Last Price"),

    /**
     * New Previous Days Closing Price The Last Adjusted Closing Price Or Lp Midpoint
     */
    NEW_PREVIOUS_DAYS_CLOSING_PRICE_THE_LAST_ADJUSTED_CLOSING_PRICE_OR_LP_MIDPOINT(34, "New Previous Days Closing Price The Last Adjusted Closing Price Or Lp Midpoint"),

    /**
     * Daily Settlement Price
     */
    DAILY_SETTLEMENT_PRICE(35, "Daily Settlement Price"),

    /**
     * Final Settlement Price
     */
    FINAL_SETTLEMENT_PRICE(36, "Final Settlement Price"),

    /**
     * Theoretical Price
     */
    THEORETICAL_PRICE(37, "Theoretical Price"),

    /**
     * Alternative Indicative Price Aip
     */
    ALTERNATIVE_INDICATIVE_PRICE_AIP(51, "Alternative Indicative Price Aip");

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
            case 2 -> Optional.of(BID_PRICE);
            case 3 -> Optional.of(ASK_PRICE);
            case 30 -> Optional.of(FIRST_TRADED_PRICE_OF_THE_DAY);
            case 33 -> Optional.of(NEW_LAST_PRICE);
            case 34 -> Optional.of(NEW_PREVIOUS_DAYS_CLOSING_PRICE_THE_LAST_ADJUSTED_CLOSING_PRICE_OR_LP_MIDPOINT);
            case 35 -> Optional.of(DAILY_SETTLEMENT_PRICE);
            case 36 -> Optional.of(FINAL_SETTLEMENT_PRICE);
            case 37 -> Optional.of(THEORETICAL_PRICE);
            case 51 -> Optional.of(ALTERNATIVE_INDICATIVE_PRICE_AIP);
            default -> Optional.empty();
        };
    }
}
