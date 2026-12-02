package omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.enums;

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
     * At the start of each trading day, Nasdaq Texas disseminates stock directory messages for all active symbols in the Nasdaq Texas execution system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Nasdaq Texas uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * In February 2011, the Securities and Exchange Commission (SEC) implemented changes to Rule 201 of the Regulation SHO (Reg SHO).
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * At the start of each trading day, Nasdaq Texas disseminates a spin of market participant position messages.
     */
    MARKET_PARTICIPANT_POSITION_MESSAGE('L'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Indicates the auction collar thresholds within which a paused security can reopen following a LULD Trading Pause
     */
    LULD_AUCTION_COLLAR_MESSAGE('J'),

    /**
     * The Exchange uses this message to indicate the current Operational Status of a security to the trading community.
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * This message will be generated for unattributed orders accepted by the Nasdaq Texas system.
     */
    ADD_ORDER_NO_MPID_ATTRIBUTION_MESSAGE('A'),

    /**
     * This message will be generated for attributed orders and quotations accepted by the Nasdaq Texas system.
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part at a price different from the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order on the book is being cancelled. All remaining shares are no longer accessible so the order must be removed from the book.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order on the book has been cancel-replaced.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * The Trade Message is designed to provide execution details for normal match events involving non-displayable order types.
     */
    NON_CROSS_TRADE_MESSAGE('P'),

    /**
     * Cross Trade message indicates that Nasdaq Texas has completed its cross process for a specific security.
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Broken Trade Message is sent whenever an execution on Nasdaq Texas is broken.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Nasdaq Texas disseminates NOII data at 5-second intervals in the minutes leading up to the Nasdaq Opening Cross and Nasdaq Closing Cross.
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I'),

    /**
     * Indicates price improving interest of the Bid, Ask or both the Bid and Ask for a security.
     */
    RETAIL_INTEREST_MESSAGE('N');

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
