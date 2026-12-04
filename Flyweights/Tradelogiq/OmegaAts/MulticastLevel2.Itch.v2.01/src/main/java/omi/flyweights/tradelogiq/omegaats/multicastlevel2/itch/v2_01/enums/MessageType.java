package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, Tradelogiq disseminates stock directory messages for all supported securities.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Extended Stock Directory messages carry the additional reference data of bonds, debentures, rights, notes and warrants.
     */
    EXTENDED_STOCK_DIRECTORY_MESSAGE('r'),

    /**
     * Tradelogiq uses this administrative message to indicate the current trading status of a security.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * An Add Order Message indicates that a new order has been accepted by Omega ATS or Lynx ATS and was added to the visible order book.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an order on the book is executed at a display price different from the original.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is being cancelled.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order on the book has been cancelled and replaced.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * The Trade Message is designed to provide execution details for normal match events involving non-displayed order types.
     */
    TRADE_MESSAGE('P'),

    /**
     * Cross trades are only accepted on Omega ATS.
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Trade Bust message is sent whenever an execution on Omega ATS or Lynx ATS is cancelled.
     */
    TRADE_BUST_MESSAGE('B'),

    /**
     * The Trade Amend/Correction message is sent whenever an execution on Omega ATS or Lynx ATS is amended.
     */
    TRADE_AMEND_MESSAGE('M');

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
