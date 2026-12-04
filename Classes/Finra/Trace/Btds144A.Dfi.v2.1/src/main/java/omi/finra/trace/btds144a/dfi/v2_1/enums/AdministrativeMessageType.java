package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Administrative message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdministrativeMessageType {

    /**
     * Price summary message disseminated for each 144A security that traded during the day during the normal trading hours
     */
    DAILY_TRADE_SUMMARY_MESSAGE('E', "Price summary message disseminated for each 144A security that traded during the day during the normal trading hours"),

    /**
     * Disseminated when a trading halt is instituted or removed for a 144A security
     */
    TRADING_HALT_MESSAGE('H', "Disseminated when a trading halt is instituted or removed for a 144A security"),

    /**
     * Free-form text message format to relay general administrative information
     */
    GENERAL_ADMINISTRATIVE_MESSAGE('A', "Free-form text message format to relay general administrative information"),

    /**
     * End of day market breadth aggregate data for Trace eligible publicly traded securities
     */
    MARKET_BREADTH_MESSAGE('1', "End of day market breadth aggregate data for Trace eligible publicly traded securities"),

    /**
     * End of day market sentiment aggregate data for all securities
     */
    MARKET_SENTIMENT_ALL_SECURITIES_MESSAGE('2', "End of day market sentiment aggregate data for all securities"),

    /**
     * End of day market sentiment aggregate data for investment grade bonds
     */
    MARKET_SENTIMENT_INVESTMENT_GRADE_MESSAGE('3', "End of day market sentiment aggregate data for investment grade bonds"),

    /**
     * End of day market sentiment aggregate data for high yield bonds
     */
    MARKET_SENTIMENT_HIGH_YIELD_MESSAGE('4', "End of day market sentiment aggregate data for high yield bonds"),

    /**
     * End of day market sentiment aggregate data for convertible bonds
     */
    MARKET_SENTIMENT_CONVERTIBLE_BONDS_MESSAGE('5', "End of day market sentiment aggregate data for convertible bonds"),

    /**
     * End of day market sentiment aggregate data for church bonds
     */
    MARKET_SENTIMENT_CHURCH_BONDS_MESSAGE('6', "End of day market sentiment aggregate data for church bonds"),

    /**
     * End of day market sentiment aggregate data for equity linked notes
     */
    MARKET_SENTIMENT_EQUITY_LINKED_NOTES_MESSAGE('7', "End of day market sentiment aggregate data for equity linked notes");

    private final char wire;

    private final String description;

    AdministrativeMessageType(char wire, String description) {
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
    public static Optional<AdministrativeMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(DAILY_TRADE_SUMMARY_MESSAGE);
            case 'H' -> Optional.of(TRADING_HALT_MESSAGE);
            case 'A' -> Optional.of(GENERAL_ADMINISTRATIVE_MESSAGE);
            case '1' -> Optional.of(MARKET_BREADTH_MESSAGE);
            case '2' -> Optional.of(MARKET_SENTIMENT_ALL_SECURITIES_MESSAGE);
            case '3' -> Optional.of(MARKET_SENTIMENT_INVESTMENT_GRADE_MESSAGE);
            case '4' -> Optional.of(MARKET_SENTIMENT_HIGH_YIELD_MESSAGE);
            case '5' -> Optional.of(MARKET_SENTIMENT_CONVERTIBLE_BONDS_MESSAGE);
            case '6' -> Optional.of(MARKET_SENTIMENT_CHURCH_BONDS_MESSAGE);
            case '7' -> Optional.of(MARKET_SENTIMENT_EQUITY_LINKED_NOTES_MESSAGE);
            default -> Optional.empty();
        };
    }
}
