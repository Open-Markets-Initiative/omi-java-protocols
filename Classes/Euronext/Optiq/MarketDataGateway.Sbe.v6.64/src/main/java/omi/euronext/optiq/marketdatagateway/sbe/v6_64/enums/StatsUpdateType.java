package omi.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

import java.util.Optional;

/**
 * statsUpdateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatsUpdateType {

    /**
     * Daily_High
     */
    DAILY_HIGH((short) 5, "Daily_High"),

    /**
     * Daily_Low
     */
    DAILY_LOW((short) 6, "Daily_Low"),

    /**
     * Yearly_High
     */
    YEARLY_HIGH((short) 7, "Yearly_High"),

    /**
     * Yearly_Low
     */
    YEARLY_LOW((short) 8, "Yearly_Low"),

    /**
     * Lifetime_High
     */
    LIFETIME_HIGH((short) 9, "Lifetime_High"),

    /**
     * Lifetime_Low
     */
    LIFETIME_LOW((short) 10, "Lifetime_Low"),

    /**
     * Variation_Last_Price
     */
    VARIATION_LAST_PRICE((short) 14, "Variation_Last_Price"),

    /**
     * Open_Price
     */
    OPEN_PRICE((short) 15, "Open_Price"),

    /**
     * Trade_Count
     */
    TRADE_COUNT((short) 16, "Trade_Count"),

    /**
     * Last_Traded_Price
     */
    LAST_TRADED_PRICE((short) 17, "Last_Traded_Price"),

    /**
     * Percent_Variation_Previous_Close
     */
    PERCENT_VARIATION_PREVIOUS_CLOSE((short) 18, "Percent_Variation_Previous_Close"),

    /**
     * Off_Book_Cumul_Qty
     */
    OFF_BOOK_CUMUL_QTY((short) 19, "Off_Book_Cumul_Qty"),

    /**
     * On_Book_Auction_Cumul_Qty
     */
    ON_BOOK_AUCTION_CUMUL_QTY((short) 21, "On_Book_Auction_Cumul_Qty"),

    /**
     * On_Book_Continuous_Cumul_Qty
     */
    ON_BOOK_CONTINUOUS_CUMUL_QTY((short) 22, "On_Book_Continuous_Cumul_Qty"),

    /**
     * On_and_Off_Book_Cumul_Qty
     */
    ON_AND_OFF_BOOK_CUMUL_QTY((short) 23, "On_and_Off_Book_Cumul_Qty"),

    /**
     * Lifetime_Contract_High
     */
    LIFETIME_CONTRACT_HIGH((short) 24, "Lifetime_Contract_High"),

    /**
     * Lifetime_Contract_Low
     */
    LIFETIME_CONTRACT_LOW((short) 25, "Lifetime_Contract_Low");

    private final short wire;

    private final String description;

    StatsUpdateType(short wire, String description) {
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
    public static Optional<StatsUpdateType> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(DAILY_HIGH);
            case 6 -> Optional.of(DAILY_LOW);
            case 7 -> Optional.of(YEARLY_HIGH);
            case 8 -> Optional.of(YEARLY_LOW);
            case 9 -> Optional.of(LIFETIME_HIGH);
            case 10 -> Optional.of(LIFETIME_LOW);
            case 14 -> Optional.of(VARIATION_LAST_PRICE);
            case 15 -> Optional.of(OPEN_PRICE);
            case 16 -> Optional.of(TRADE_COUNT);
            case 17 -> Optional.of(LAST_TRADED_PRICE);
            case 18 -> Optional.of(PERCENT_VARIATION_PREVIOUS_CLOSE);
            case 19 -> Optional.of(OFF_BOOK_CUMUL_QTY);
            case 21 -> Optional.of(ON_BOOK_AUCTION_CUMUL_QTY);
            case 22 -> Optional.of(ON_BOOK_CONTINUOUS_CUMUL_QTY);
            case 23 -> Optional.of(ON_AND_OFF_BOOK_CUMUL_QTY);
            case 24 -> Optional.of(LIFETIME_CONTRACT_HIGH);
            case 25 -> Optional.of(LIFETIME_CONTRACT_LOW);
            default -> Optional.empty();
        };
    }
}
