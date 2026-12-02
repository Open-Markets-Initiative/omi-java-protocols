package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1'),

    /**
     * This is the message format that will be used to disseminate all Option series traded on PEARL for the current session. The product ID sent in this message is what will be disseminated in Top of Market BBO and Last Sale messages.
     */
    SERIES_UPDATE_MESSAGE('P'),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S'),

    /**
     * This is the message format that will be used to disseminate each side of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
     */
    COMPACT_TOP_OF_MARKET_BID_MESSAGE('B'),

    /**
     * This is the message format that will be used to disseminate each side of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
     */
    COMPACT_TOP_OF_MARKET_BEST_OFFER_MESSAGE('O'),

    /**
     * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
     */
    WIDE_TOP_OF_MARKET_BEST_BID_MESSAGE('W'),

    /**
     * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
     */
    WIDE_TOP_OF_MARKET_BEST_OFFER_MESSAGE('A'),

    /**
     * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
     */
    COMPACT_DOUBLE_SIDED_TOP_OF_MARKET_MESSAGE('d'),

    /**
     * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with high premiums or large aggregate PEARL Best Bid or Offer (PBBO) sizes.
     */
    WIDE_DOUBLE_SIDED_TOP_OF_MARKET_MESSAGE('D'),

    /**
     * This is the message format that will be used to disseminate Trades that are resulting from executions on PEARL during the current trading session.
     */
    LAST_SALE_MESSAGE('T'),

    /**
     * This is the message format that will be used to disseminate canceled Trades that are resulting from Trade cancellations or corrections on PEARL during the current trading session.
     */
    TRADE_CANCEL_MESSAGE('X'),

    /**
     * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
     */
    UNDERLYING_TRADING_STATUS_NOTIFICATION('H');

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
