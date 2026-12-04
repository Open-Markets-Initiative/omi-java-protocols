package omi.miax.miaxoptions.topofmarket.mach.v1_3_a.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1', "This is the message format that will be used to disseminate the \u201Cseconds\u201D part of the timestamp that is applicable to all messages that are sent in the current second."),

    /**
     * This is the message format that will be used to disseminate all Option series traded on MIAX for the current session. The product ID sent in this message is what will be disseminated in Top of Market BBO and Last Sale messages.
     */
    SERIES_UPDATE_MESSAGE('P', "This is the message format that will be used to disseminate all Option series traded on MIAX for the current session. The product ID sent in this message is what will be disseminated in Top of Market BBO and Last Sale messages."),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S', "This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems."),

    /**
     * This is the message format that will be used to disseminate each side of the MIAX Top of Market for options with low premiums and small aggregate MIAX Best Bid or Offer (MBBO) size.
     */
    TOP_OF_MARKET_BID_COMPACT_MESSAGE('B', "This is the message format that will be used to disseminate each side of the MIAX Top of Market for options with low premiums and small aggregate MIAX Best Bid or Offer (MBBO) size."),

    /**
     * This is the message format that will be used to disseminate each side of the MIAX Top of Market for options with low premiums and small aggregate MIAX Best Bid or Offer (MBBO) size.
     */
    TOP_OF_MARKET_OFFER_COMPACT_MESSAGE('O', "This is the message format that will be used to disseminate each side of the MIAX Top of Market for options with low premiums and small aggregate MIAX Best Bid or Offer (MBBO) size."),

    /**
     * This is the message format that will be used to disseminate MIAX Top of Market for options with high premiums or large aggregate MIAX Best Bid or Offer (MBBO) size.
     */
    TOP_OF_MARKET_BID_WIDE_MESSAGE('W', "This is the message format that will be used to disseminate MIAX Top of Market for options with high premiums or large aggregate MIAX Best Bid or Offer (MBBO) size."),

    /**
     * This is the message format that will be used to disseminate MIAX Top of Market for options with high premiums or large aggregate MIAX Best Bid or Offer (MBBO) size.
     */
    TOP_OF_MARKET_OFFER_WIDE_MESSAGE('A', "This is the message format that will be used to disseminate MIAX Top of Market for options with high premiums or large aggregate MIAX Best Bid or Offer (MBBO) size."),

    /**
     * This is the message format that will be used to disseminate Trades that are resulting from executions on MIAX during the current trading session.
     */
    LAST_SALE_MESSAGE('T', "This is the message format that will be used to disseminate Trades that are resulting from executions on MIAX during the current trading session."),

    /**
     * This is the message format that will be used to disseminate canceled Trades that are resulting from Trade cancellations or corrections on MIAX during the current trading session
     */
    TRADE_CANCEL_MESSAGE('X', "This is the message format that will be used to disseminate canceled Trades that are resulting from Trade cancellations or corrections on MIAX during the current trading session"),

    /**
     * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX.
     */
    LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE('L', "This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SYSTEM_TIME_MESSAGE);
            case 'P' -> Optional.of(SERIES_UPDATE_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_STATE_MESSAGE);
            case 'B' -> Optional.of(TOP_OF_MARKET_BID_COMPACT_MESSAGE);
            case 'O' -> Optional.of(TOP_OF_MARKET_OFFER_COMPACT_MESSAGE);
            case 'W' -> Optional.of(TOP_OF_MARKET_BID_WIDE_MESSAGE);
            case 'A' -> Optional.of(TOP_OF_MARKET_OFFER_WIDE_MESSAGE);
            case 'T' -> Optional.of(LAST_SALE_MESSAGE);
            case 'X' -> Optional.of(TRADE_CANCEL_MESSAGE);
            case 'L' -> Optional.of(LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
