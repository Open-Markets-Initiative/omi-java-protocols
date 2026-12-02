package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, PHLX disseminates directory messages for all symbols trading on the PHLX option system.
     */
    OPTIONS_DIRECTORY_MESSAGE('D'),

    /**
     * Whenever a complex order is added in the system for an underlying, the order is normalized and results in either the creation of a new complex strategy or is added to an existing strategy. A Complex Order Strategy Message containing the strategy definition will be sent.
     */
    COMPLEX_ORDER_STRATEGY_MESSAGE('R'),

    /**
     * PHLX uses this administrative message to indicate the current trading status of an index or equity option within the PHLX Options Market.
     */
    SECURITY_TRADING_ACTION_MESSAGE('H'),

    /**
     * PHLX uses this administrative message to indicate the current trading status of a strategy within the PHLX Options Market.
     */
    COMPLEX_TRADING_ACTION_MESSAGE('I'),

    /**
     * PHLX uses this administrative message to indicate when an option has completed the opening process and is now available for auto execution or when the option has closed and is no longer available for auto execution.
     */
    SECURITY_OPEN_CLOSED_MESSAGE('P'),

    /**
     * PHLX uses this administrative message to indicate when a strategy has completed the opening process or when the strategy has closed and is no longer available for auto execution.
     */
    STRATEGY_OPEN_CLOSED_MESSAGE('Q'),

    /**
     * When a Single Order is received or any change is made to an order, an Order message containing the current order status will be sent.
     */
    SIMPLE_ORDER_MESSAGE('O'),

    /**
     * When a Complex Order is received or any change is made to a complex order for an underlying, a Complex Order Message containing the order information will be sent.
     */
    COMPLEX_ORDER_MESSAGE('X'),

    /**
     * When a symbol goes into an auction, an Auction Notification Message is sent. Also if any auction parameters change during the auction, size for example, a new Auction Notification message will be sent for that symbol.
     */
    AUCTION_NOTIFICATION_MESSAGE('A'),

    /**
     * When a Complex Order Live Auction (COLA) or PIXL/Solicitation auction starts for a strategy of an underlying, a COLA/PIXL/Solicitation notification message containing the auction information will be sent.
     */
    COMPLEX_AUCTION_NOTIFICATION_MESSAGE('C'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete. The firms can then use this sequence number to resume on the real time Mold channel. Only for SoupBINTCP.
     */
    END_OF_REPLAY_SEQUENCE_MESSAGE('M');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
