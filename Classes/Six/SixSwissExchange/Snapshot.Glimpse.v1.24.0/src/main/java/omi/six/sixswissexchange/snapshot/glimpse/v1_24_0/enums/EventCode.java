package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

import java.util.Optional;

/**
 * Event Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Break. State changes to Break
     */
    BREAK('A', "Break. State changes to Break"),

    /**
     * Resumption after Break. State changes to Trading
     */
    RESUMPTION_AFTER_BREAK('B', "Resumption after Break. State changes to Trading"),

    /**
     * End of messages. Last message sent
     */
    END_OF_MESSAGES('C', "End of messages. Last message sent"),

    /**
     * End of System Hours. The Exchange is closed and will not accept any new orders
     */
    END_OF_SYSTEM_HOURS('E', "End of System Hours. The Exchange is closed and will not accept any new orders"),

    /**
     * Start of Accepting. State changes to Accepting
     */
    START_OF_ACCEPTING('I', "Start of Accepting. State changes to Accepting"),

    /**
     * End of Market Hours. State changes to Post Trading
     */
    END_OF_MARKET_HOURS('M', "End of Market Hours. State changes to Post Trading"),

    /**
     * Start of messages. This is the first IMI message sent
     */
    START_OF_MESSAGES('O', "Start of messages. This is the first IMI message sent"),

    /**
     * Start of Market Hours. State changes to Trading
     */
    START_OF_MARKET_HOURS('Q', "Start of Market Hours. State changes to Trading"),

    /**
     * Start of System Hours. State changes to Pre-opening
     */
    START_OF_SYSTEM_HOURS('S', "Start of System Hours. State changes to Pre-opening"),

    /**
     * Auction closes. State changes to Trading-At-Last or Post Trading
     */
    AUCTION_CLOSES('U', "Auction closes. State changes to Trading-At-Last or Post Trading"),

    /**
     * Auction starts. State changes to Closing Auction
     */
    AUCTION_STARTS('V', "Auction starts. State changes to Closing Auction"),

    /**
     * Start of Trading-At-Last
     */
    START_OF_TRADING_AT_LAST('T', "Start of Trading-At-Last"),

    /**
     * End of Trading-At-Last. State changes to Post-Trading
     */
    END_OF_TRADING_AT_LAST('L', "End of Trading-At-Last. State changes to Post-Trading"),

    /**
     * Blank: sent for an Orderbook that is synchronized with its group level
     */
    SYNCHRONIZED_WITH_GROUP(' ', "Blank: sent for an Orderbook that is synchronized with its group level");

    private final char wire;

    private final String description;

    EventCode(char wire, String description) {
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
    public static Optional<EventCode> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(BREAK);
            case 'B' -> Optional.of(RESUMPTION_AFTER_BREAK);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            case 'E' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'I' -> Optional.of(START_OF_ACCEPTING);
            case 'M' -> Optional.of(END_OF_MARKET_HOURS);
            case 'O' -> Optional.of(START_OF_MESSAGES);
            case 'Q' -> Optional.of(START_OF_MARKET_HOURS);
            case 'S' -> Optional.of(START_OF_SYSTEM_HOURS);
            case 'U' -> Optional.of(AUCTION_CLOSES);
            case 'V' -> Optional.of(AUCTION_STARTS);
            case 'T' -> Optional.of(START_OF_TRADING_AT_LAST);
            case 'L' -> Optional.of(END_OF_TRADING_AT_LAST);
            case ' ' -> Optional.of(SYNCHRONIZED_WITH_GROUP);
            default -> Optional.empty();
        };
    }
}
