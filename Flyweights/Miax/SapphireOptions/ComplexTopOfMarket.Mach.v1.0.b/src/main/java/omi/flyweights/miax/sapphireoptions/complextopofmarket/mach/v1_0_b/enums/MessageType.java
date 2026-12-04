package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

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
     * This is the message format that will be used to disseminate all Option series traded on Sapphire for the current session.
     */
    SIMPLE_SERIES_UPDATE_MESSAGE('P'),

    /**
     * This is the message format that will be used to disseminate stock option strategies traded on Sapphire for the current session.
     */
    COMPLEX_STRATEGY_DEFINITION_MESSAGE('C'),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S'),

    /**
     * This is the message format that will be used to disseminate each side of the Sapphire Complex Top of Market for strategies with low Net Price and small aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Bid side.
     */
    COMPLEX_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_FORMAT_BID_MESSAGE('b'),

    /**
     * This is the message format that will be used to disseminate each side of the Sapphire Complex Top of Market for strategies with low Net Price and small aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Offer side.
     */
    COMPLEX_TOP_OF_MARKET_BEST_BID_OR_OFFER_COMPACT_FORMAT_OFFER_MESSAGE('o'),

    /**
     * This is the message format that will be used to disseminate Sapphire Complex Top of Market for strategies with high net price or large aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Bid side.
     */
    COMPLEX_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_FORMAT_BID_MESSAGE('e'),

    /**
     * This is the message format that will be used to disseminate Sapphire Complex Top of Market for strategies with high net price or large aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Offer side.
     */
    COMPLEX_TOP_OF_MARKET_BEST_BID_OR_OFFER_WIDE_FORMAT_OFFER_MESSAGE('f'),

    /**
     * This is the message format that will be used to disseminate both sides of the Sapphire top of market for strategies (cSBBO) with low net price and small aggregate size.
     */
    COMPLEX_DOUBLE_SIDED_TOP_OF_MARKET_BEST_BID_AND_OFFER_COMPACT_FORMAT_MESSAGE('m'),

    /**
     * This is the message format that will be used to disseminate both sides of the Sapphire top of market for strategies (cSBBO) with net prices or aggregate sizes which cannot be specified in the compact format.
     */
    COMPLEX_DOUBLE_SIDED_TOP_OF_MARKET_BEST_BID_AND_OFFER_WIDE_FORMAT_MESSAGE('w'),

    /**
     * This is the message format that will be used to disseminate Trades that are resulting from executions on Sapphire during the current trading session.
     */
    STRATEGY_LAST_SALE_MESSAGE('t'),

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
