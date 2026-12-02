package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Market data redistributors should process this message to populate the Financial Status Indicator (required display field) and the Market Category (recommended display field) for NASDAQ-listed issues.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Nasdaq processes orders based on the most Reg SHO Restriction status value
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * Nasdaq will send out this message only if Nasdaq Operations changes the status of a market participant firm in an issue
     */
    MARKET_PARTICIPANT_POSITION_MESSAGE('L'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_STATUS_LEVEL_MESSAGE('W'),

    /**
     * Indicates the anticipated IPO quotation release time of a security.
     */
    IPO_QUOTING_PERIOD_UPDATE('K'),

    /**
     * Indicates the auction collar thresholds within which a paused security can reopen following a LULD trading pause
     */
    LULD_AUCTION_COLLAR_MESSAGE('J'),

    /**
     * An Operational Halt means that there has been an interruption of service on the identified security impacting only the designated Market Center
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * This message will be generated for unattributed orders accepted by the Nasdaq system
     */
    ADD_ORDER_NO_MPID_ATTRIBUTION_MESSAGE('A'),

    /**
     * This message will be generated for attributed orders and quotations accepted by the Nasdaq system
     */
    ADD_ORDER_WITH_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part at a price different from the initial display price
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order on the book is being cancelled
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order on the book has been cancel-replaced
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Trade Messages should be included in NASDAQ time-and-sales displays as well as volume and other market statistics
     */
    NON_CROSS_TRADE_MESSAGE('P'),

    /**
     * Cross Trade message indicates that Nasdaq has completed its cross process for a specific security
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Broken Trade Message is sent whenever an execution on Nasdaq is broken
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * NASDAQ disseminates NOII data
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I'),

    /**
     * Identifies a retail interest indication of the Bid, Ask or both the Bid and Ask for NASDAQ-listed securities.
     */
    RETAIL_PRICE_IMPROVEMENT_INDICATOR_MESSAGE('N'),

    /**
     * This message is disseminated only for Direct Listing with Capital Raise (DLCR) securities
     */
    DIRECT_LISTING_WITH_CAPITAL_RAISE_PRICE_DISCOVERY_MESSAGE('O');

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
