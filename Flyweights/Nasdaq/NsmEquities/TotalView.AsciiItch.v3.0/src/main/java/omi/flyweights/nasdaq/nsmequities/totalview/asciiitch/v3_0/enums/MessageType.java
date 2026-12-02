package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one TotalView-ITCH 3.0 message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * This message is sent every millisecond for which at least one TotalView-ITCH 3.0 message is being generated.
     */
    MILLISECONDS_MESSAGE('M'),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, NASDAQ disseminates stock directory messages for all active symbols in Single Book.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * At the start of each trading day, NASDAQ disseminates a spin of market participant position messages. Throughout the day, NASDAQ will send out this message only if NASDAQ Operations changes the status of a market participant firm in an issue.
     */
    MARKET_PARTICIPANT_POSITION_MESSAGE('L'),

    /**
     * An Add Order Message indicates that a new order has been accepted by the NASDAQ system and was added to the displayable book. This message will be generated for unattributed orders in the NASDAQ Single Book system.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * This message will be generated for attributed orders and quotations entered into the NASDAQ Single Book system.
     */
    ADD_ORDER_WITH_MPID_MESSAGE('F'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part at a price different from the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order on the book is being cancelled. All remaining shares are no longer accessible so the order should be removed from the book.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * The Trade Message is designed to provide execution details for normal match events involving non-displayable order types.
     */
    TRADE_MESSAGE('P'),

    /**
     * Cross Trade message indicates that NASDAQ has completed its cross process for a specific security.
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Broken Trade Message is sent whenever an execution on NASDAQ is broken.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * NOII data is disseminated at 5-second intervals in the minutes leading up to the NASDAQ Opening Cross, NASDAQ Closing Cross, and NASDAQ IPO/Halt Cross.
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I');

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
