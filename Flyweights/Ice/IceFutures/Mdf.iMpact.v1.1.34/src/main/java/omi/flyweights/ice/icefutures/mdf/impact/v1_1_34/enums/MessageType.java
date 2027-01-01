package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The market snapshot message is the same for full order depth and price level snapshot channel.
     */
    MARKET_SNAPSHOT_MESSAGE('C'),

    /**
     * A trade with IsSystemPricedLeg equal to ‘Y’ should not be used for the last price, High, Low and Open. Also please refer to Appendix B on how to handle market stats for given OffTradeMarketType. This message will not be sent for trades in Endex Spot markets.
     */
    TRADE_MESSAGE('G'),

    /**
     * This message will be sent only upon trade in spot markets and it will be rendered on spot market channels.
     */
    SPOT_MARKET_TRADE_MESSAGE('Y'),

    /**
     * This message is sent when a trade is put under investigation or the investigation is completed. Client can use the market ID and order ID to find and flag the original trade if needed.
     */
    INVESTIGATED_TRADE_MESSAGE('H'),

    /**
     * This message is sent when a trade is cancelled.
     */
    CANCELLED_TRADE_MESSAGE('I'),

    /**
     * This is usually sent after a trade or cancelled trade message.
     */
    MARKET_STATISTICS_MESSAGE('J'),

    /**
     * Market State Change Message
     */
    MARKET_STATE_CHANGE_MESSAGE('K'),

    /**
     * System Text Message
     */
    SYSTEM_TEXT_MESSAGE('L'),

    /**
     * Open Interest Message
     */
    OPEN_INTEREST_MESSAGE('M'),

    /**
     * Open Price Message
     */
    OPEN_PRICE_MESSAGE('N'),

    /**
     * Currently IFLX, IFLL and IFLO supports a close price published thru the iMpact Price feed and WebICE when the market closes. For IFLL and IFLO, the close price is an anchor price per market at the time market closes. For IFLX, it is merely a copy of the markets’ settlement price. Beginning 22 February 2016 ICE will no longer publish a close price on the front end systems for IFLX. All exchange web reports will display close price as Last traded price per market, as we do for IFUS Ags. IFLL and IFLO will continue to publish close price as it does today.
     */
    CLOSE_PRICE_MESSAGE('c'),

    /**
     * Settlement prices could be official or unofficial. For a given market, the exchange usually sends out unofficial price before the official one.
     */
    SETTLEMENT_PRICE_MESSAGE('O'),

    /**
     * The exchange sends out Marker/Index Prices when there is an update.
     */
    INDEX_PRICES_MESSAGE('z'),

    /**
     * The message is streamed to client when market is closed and settlement price is available for the current trading day. This message is supported for both options and non-options markets.
     */
    END_OF_DAY_MARKET_SUMMARY_MESSAGE('u'),

    /**
     * Market Event Message
     */
    MARKET_EVENT_MESSAGE('f'),

    /**
     * This message contains the estimate of what the opening price could be, based on the orders in the market or previous settlement price.
     */
    PRE_OPEN_PRICE_INDICATOR_MESSAGE('g'),

    /**
     * This message will be sent out if there is strip date change during the trading session. If client does not care about strip date changes, client should ignore these messages.
     */
    STRIP_INFO_MESSAGE('i'),

    /**
     * Interval Price Limit (IPL) might be enabled for certain markets. IPL check is to prevent sudden movements (in both directions) in the market during a short period of time.
     */
    INTERVAL_PRICE_LIMIT_NOTIFICATION_MESSAGE('V'),

    /**
     * New Futures Strategy Definition messages will be sent out when new UDS markets for futures are created.
     */
    NEW_FUTURES_STRATEGY_DEFINITION_MESSAGE('9'),

    /**
     * New Expiry message will be sent out when a new equity market is created during the day.
     */
    NEW_EXPIRY_MESSAGE('R'),

    /**
     * The Special Field Message is used to send extra information on existing messages.
     */
    SPECIAL_FIELD_MESSAGE('b'),

    /**
     * This message is for orders in snapshot only. It is different from the order message for incremental updates.
     */
    MARKET_SNAPSHOT_ORDER_MESSAGE('D'),

    /**
     * Client should add the order to book if it is not there already. Otherwise, just overwrite the existing order.
     */
    ADD_OR_MODIFY_ORDER_MESSAGE('E'),

    /**
     * Upon receipt of this message, client should remove the order from its local book.
     */
    DELETE_ORDER_MESSAGE('F'),

    /**
     * This message indicates where a bundle of messages starts or ends.
     */
    MESSAGE_BUNDLE_MARKER('T'),

    /**
     * This message supports ICE Benchmark Administration’s (IBA) electronic Gold and Silver Auction and it is disseminated when there is a transition of the fixing market.
     */
    FIXING_TRANSITION_MESSAGE('3'),

    /**
     * This message supports ICE Benchmark Administration’s (IBA) electronic Gold and Silver Auction and it is disseminated at the end of each auction round, and again once the auction end, and the final price is published.
     */
    FIXING_LOCKDOWN_MESSAGE('4'),

    /**
     * This message supports ICE Benchmark Administration’s (IBA) electronic Gold and Silver Auction and is disseminated at the end of the final auction when the final price is published
     */
    FIXING_INDICATIVE_PRICE_MESSAGE_MESSAGE('0'),

    /**
     * This message will be sent in rare cases when the last bundle of a transaction is filtered out and the IsTransactionEnd=Y marker cannot be sent.
     */
    TRANSACTION_END_MARKER_FOR_EMPTY_LAST_BUNDLE_MESSAGE('e'),

    /**
     * This message is for price level in snapshot only.
     */
    MARKET_SNAPSHOT_PRICE_LEVEL_MESSAGE('m'),

    /**
     * Upon receipt of this message, client should add/insert a price level at the specified position in the book for the given market, and push down the price levels that were previously at or below that position.
     */
    ADD_PRICE_LEVEL_MESSAGE('t'),

    /**
     * Upon receipt of this message, client should update the price level at the specified position in its book for the given market.
     */
    CHANGE_PRICE_LEVEL_MESSAGE('s'),

    /**
     * Upon receipt of this message, client should remove the price level at the specified position in its book for the given market.
     */
    DELETE_PRICE_LEVEL_MESSAGE('r'),

    /**
     * New Options Strategy Definition messages will be sent out when new UDS markets for options are created.
     */
    NEW_OPTIONS_STRATEGY_DEFINITION_MESSAGE('U'),

    /**
     * New Options Market Definition messages will be sent out when new options markets are created.
     */
    NEW_OPTIONS_MARKET_DEFINITION_MESSAGE('l'),

    /**
     * Request for Quote Message.
     */
    RFQ_MESSAGE('k'),

    /**
     * Option Open Interest Message
     */
    OPTION_OPEN_INTEREST_MESSAGE('v'),

    /**
     * Option settlement prices could be official or unofficial. For a given market, the exchange usually sends out unofficial price before the official one.
     */
    OPTION_SETTLEMENT_PRICE_MESSAGE('w'),

    /**
     * Old style options markets are not pre-defined and do not have their own market IDs. Deals and market statistics for old style options will be sent out via this message type. These messages can be ignored if clients are not interested in old style options. Currently it is only used for OTC options (except Henry Hub).
     */
    OLD_STYLE_OPTIONS_TRADE_AND_MARKET_STATS_MESSAGE('W');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
