package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Signal a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Disseminates stock directory information for all active symbols in the Nasdaq execution system
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Indicates the current trading status of a security to the trading community
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Indicates the Reg SHO Short Sale Price Test Restriction status for a security
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * Provides the Primary Market Maker status, Market Maker mode and Market Participant state for each Nasdaq market participant firm registered in an issue
     */
    MARKET_PARTICIPANT_POSITION_MESSAGE('P'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Indicates the anticipated IPO quotation release time of a security
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K'),

    /**
     * Indicates the auction collar thresholds within which a paused security can reopen following a LULD Trading Pause
     */
    LULD_AUCTION_COLLAR_MESSAGE('J'),

    /**
     * Indicates the current Operational Status of a security specific to the designated Market Center
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * Disseminated whenever the aggregated position at a price level changes
     */
    PRICE_LEVEL_UPDATE_MESSAGE('U'),

    /**
     * Net Order Imbalance Indicator disseminated for Opening, Closing, Halt/IPO/Pause, and Extended Trading Close crosses
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I'),

    /**
     * Identifies a retail interest indication of the Bid, Ask or both for Nasdaq-listed securities
     */
    RETAIL_PRICE_IMPROVEMENT_INDICATOR_MESSAGE('N'),

    /**
     * Disseminated only for Direct Listing with Capital Raise securities once per second after the DLCR volatility test has successfully passed
     */
    DIRECT_LISTING_WITH_CAPITAL_RAISE_PRICE_DISCOVERY_MESSAGE('O');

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
