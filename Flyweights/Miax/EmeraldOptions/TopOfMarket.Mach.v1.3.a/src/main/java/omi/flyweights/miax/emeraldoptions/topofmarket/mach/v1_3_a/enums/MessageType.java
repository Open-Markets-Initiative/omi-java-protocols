package omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the "seconds" part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1'),

    /**
     * This is the message format that will be used to disseminate all Option series traded on Emerald for the current session. The product ID sent in this message is what will be disseminated in Top of Market BBO and Last Sale messages.
     */
    SIMPLE_SERIES_UPDATE_MESSAGE('P'),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S'),

    /**
     * This is the message format that will be used to disseminate each side of the Emerald Simple Top of Market for options with low premiums and small aggregate Emerald Best Bid or Offer (EBBO) size. "B" = Simple Top of Market on Bid side.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_BID_MESSAGE('B'),

    /**
     * Simple Top of Market on Bid side with Priority Customer establishing new aggressive price. Compact format for options with low premiums and small aggregate Emerald Best Bid or Offer (EBBO) size.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_BID_WITH_PRIORITY_CUSTOMER_MESSAGE('h'),

    /**
     * This is the message format that will be used to disseminate each side of the Emerald Simple Top of Market for options with low premiums and small aggregate Emerald Best Bid or Offer (EBBO) size. "O" = Simple Top of Market on Offer side.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_OFFER_MESSAGE('O'),

    /**
     * Simple Top of Market on Offer side with Priority Customer establishing new aggressive price. Compact format for options with low premiums and small aggregate Emerald Best Bid or Offer (EBBO) size.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_OFFER_WITH_PRIORITY_CUSTOMER_MESSAGE('i'),

    /**
     * This is the message format that will be used to disseminate Emerald Simple Top of Market for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) size. "W" = Simple Top of Market on Bid side (wide).
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_BID_MESSAGE('W'),

    /**
     * Simple Top of Market on Bid side with Priority Customer establishing new aggressive price. Wide format for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) size.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_BID_WITH_PRIORITY_CUSTOMER_MESSAGE('j'),

    /**
     * This is the message format that will be used to disseminate Emerald Simple Top of Market for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) size. "A" = Simple Top of Market on Offer side (wide).
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_OFFER_MESSAGE('A'),

    /**
     * Simple Top of Market on Offer side with Priority Customer establishing new aggressive price. Wide format for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) size.
     */
    SIMPLE_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_OFFER_WITH_PRIORITY_CUSTOMER_MESSAGE('k'),

    /**
     * This is the message format that will be used in the real-time feed and refresh service to disseminate both sides of the Emerald Simple Top of Market for options with low premiums and small aggregate Emerald Best Bid or Offer (EBBO) size.
     */
    SIMPLE_DOUBLE_SIDED_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_MESSAGE('d'),

    /**
     * This is the message format that will be used in the real-time feed and refresh service to disseminate both sides of the Emerald Simple Top of Market for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) sizes.
     */
    SIMPLE_DOUBLE_SIDED_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_MESSAGE('D'),

    /**
     * This is the message format that will be used to disseminate Trades that are resulting from executions on Emerald during the current trading session.
     */
    LAST_SALE_MESSAGE('T'),

    /**
     * This is the message format that will be used to disseminate canceled Trades that are resulting from Trade cancellations or corrections on Emerald during the current trading session.
     */
    TRADE_CANCEL_MESSAGE('X'),

    /**
     * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
     */
    UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE('H');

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
