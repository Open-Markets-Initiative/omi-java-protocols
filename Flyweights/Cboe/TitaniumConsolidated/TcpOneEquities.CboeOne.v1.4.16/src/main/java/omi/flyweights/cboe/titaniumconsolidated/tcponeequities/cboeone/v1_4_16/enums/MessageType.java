package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_16.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Cboe One Login message is the first message sent to the server by a user's process after its connection to the server is established.
     */
    CBOE_ONE_LOGIN_MESSAGE((short) 160),

    /**
     * The Login Response message is sent by the server to a user's process in response to a Login message.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * The Replay Complete message is sent to indicate that messages related to refreshing the state of the Cboe books have been delivered.
     */
    REPLAY_COMPLETE_MESSAGE((short) 161),

    /**
     * The Clear Quote message instructs feed recipients to clear all quotes and Summary and/or ADAP information for the specified symbol on the specified market(s).
     */
    CLEAR_QUOTE_MESSAGE((short) 162),

    /**
     * The Fractional Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One US Exchanges.
     */
    FRACTIONAL_SYMBOL_SUMMARY_MESSAGE((short) 231),

    /**
     * The Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol.
     */
    BEST_QUOTE_UPDATE_MESSAGE((short) 165),

    /**
     * The Cboe Market Status message is disseminated to reflect a change in the status of a market.
     */
    CBOE_MARKET_STATUS_MESSAGE((short) 166),

    /**
     * Each ADAP message delivers one or more updates for a Symbol's ADAP book. Each ADAP message contains one or more ADAP Block messages.
     */
    ADAP_MESSAGE((short) 167),

    /**
     * The Retail Price Improvement (RPI) message is a retail liquidity indicator that includes symbol and side, but not price and size.
     */
    RPI_MESSAGE((short) 168),

    /**
     * Fractional Trade messages are sent when an order is executed in whole or in part on a Cboe exchange.
     */
    FRACTIONAL_TRADE_MESSAGE((short) 232),

    /**
     * The Fractional Trade Break message is sent whenever an execution on a Cboe exchange is broken.
     */
    FRACTIONAL_TRADE_BREAK_MESSAGE((short) 233),

    /**
     * The Trading Status message is used to indicate the current trading status of a security on a Cboe exchange.
     */
    TRADING_STATUS_MESSAGE((short) 171),

    /**
     * The Opening/Closing Price message is used to indicate the Opening or Closing price of a security on any of the Cboe markets and the primary listing market.
     */
    OPENING_CLOSING_PRICE_MESSAGE((short) 176),

    /**
     * The Fractional End of Day Summary message is used to give a consolidated, high-level overview of a security for the day.
     */
    FRACTIONAL_END_OF_DAY_SUMMARY_MESSAGE((short) 234);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
