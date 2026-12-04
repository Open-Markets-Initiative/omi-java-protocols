package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

/**
 * Event Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Break. State changes to Break
     */
    BREAK('A'),

    /**
     * Resumption after Break. State changes to Trading
     */
    RESUMPTION_AFTER_BREAK('B'),

    /**
     * End of messages. Last message sent
     */
    END_OF_MESSAGES('C'),

    /**
     * End of System Hours. The Exchange is closed and will not accept any new orders
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Start of Accepting. State changes to Accepting
     */
    START_OF_ACCEPTING('I'),

    /**
     * End of Market Hours. State changes to Post Trading
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * Start of messages. This is the first IMI message sent
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of Market Hours. State changes to Trading
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * Start of System Hours. State changes to Pre-opening
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Auction closes. State changes to Trading-At-Last or Post Trading
     */
    AUCTION_CLOSES('U'),

    /**
     * Auction starts. State changes to Closing Auction
     */
    AUCTION_STARTS('V'),

    /**
     * Start of Trading-At-Last
     */
    START_OF_TRADING_AT_LAST('T'),

    /**
     * End of Trading-At-Last. State changes to Post-Trading
     */
    END_OF_TRADING_AT_LAST('L'),

    /**
     * Blank: sent for an Orderbook that is synchronized with its group level
     */
    SYNCHRONIZED_WITH_GROUP(' ');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
