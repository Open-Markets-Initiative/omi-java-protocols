package omi.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

import java.util.Optional;

/**
 * efficientMMTTradingMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtTradingMode {

    /**
     * Undefined_Auction_equal_Uncrossing
     */
    UNDEFINED_AUCTION_EQUAL_UNCROSSING('1', "Undefined_Auction_equal_Uncrossing"),

    /**
     * Continuous_Trading
     */
    CONTINUOUS_TRADING('2', "Continuous_Trading"),

    /**
     * At_Market_Close_Trading
     */
    AT_MARKET_CLOSE_TRADING('3', "At_Market_Close_Trading"),

    /**
     * Out_of_Main_Session_Trading
     */
    OUT_OF_MAIN_SESSION_TRADING('4', "Out_of_Main_Session_Trading"),

    /**
     * Trade_Reporting_On_Exchange
     */
    TRADE_REPORTING_ON_EXCHANGE('5', "Trade_Reporting_On_Exchange"),

    /**
     * Trade_Reporting_Off_Exchange
     */
    TRADE_REPORTING_OFF_EXCHANGE('6', "Trade_Reporting_Off_Exchange"),

    /**
     * Trade_Reporting_Systematic_Internaliser
     */
    TRADE_REPORTING_SYSTEMATIC_INTERNALISER('7', "Trade_Reporting_Systematic_Internaliser"),

    /**
     * Scheduled_Intraday_Auction_equal_Uncrossing
     */
    SCHEDULED_INTRADAY_AUCTION_EQUAL_UNCROSSING('I', "Scheduled_Intraday_Auction_equal_Uncrossing"),

    /**
     * Scheduled_Closing_Auction_equal_Uncrossing
     */
    SCHEDULED_CLOSING_AUCTION_EQUAL_UNCROSSING('K', "Scheduled_Closing_Auction_equal_Uncrossing"),

    /**
     * Scheduled_Opening_Auction_equal_Uncrossing
     */
    SCHEDULED_OPENING_AUCTION_EQUAL_UNCROSSING('O', "Scheduled_Opening_Auction_equal_Uncrossing"),

    /**
     * Unscheduled_Auction_equal_Uncrossing
     */
    UNSCHEDULED_AUCTION_EQUAL_UNCROSSING('U', "Unscheduled_Auction_equal_Uncrossing"),

    /**
     * On_Demand_Auction_equal_Frequent_Batched_Auction
     */
    ON_DEMAND_AUCTION_EQUAL_FREQUENT_BATCHED_AUCTION('P', "On_Demand_Auction_equal_Frequent_Batched_Auction"),

    /**
     * efficientMMTTradingMode
     */
    NO_VALUE('0', "efficientMMTTradingMode");

    private final char wire;

    private final String description;

    EfficientMmtTradingMode(char wire, String description) {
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
    public static Optional<EfficientMmtTradingMode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(UNDEFINED_AUCTION_EQUAL_UNCROSSING);
            case '2' -> Optional.of(CONTINUOUS_TRADING);
            case '3' -> Optional.of(AT_MARKET_CLOSE_TRADING);
            case '4' -> Optional.of(OUT_OF_MAIN_SESSION_TRADING);
            case '5' -> Optional.of(TRADE_REPORTING_ON_EXCHANGE);
            case '6' -> Optional.of(TRADE_REPORTING_OFF_EXCHANGE);
            case '7' -> Optional.of(TRADE_REPORTING_SYSTEMATIC_INTERNALISER);
            case 'I' -> Optional.of(SCHEDULED_INTRADAY_AUCTION_EQUAL_UNCROSSING);
            case 'K' -> Optional.of(SCHEDULED_CLOSING_AUCTION_EQUAL_UNCROSSING);
            case 'O' -> Optional.of(SCHEDULED_OPENING_AUCTION_EQUAL_UNCROSSING);
            case 'U' -> Optional.of(UNSCHEDULED_AUCTION_EQUAL_UNCROSSING);
            case 'P' -> Optional.of(ON_DEMAND_AUCTION_EQUAL_FREQUENT_BATCHED_AUCTION);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
