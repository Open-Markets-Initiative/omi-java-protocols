package omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.enums;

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
     * Indicates the current Operational Status of a security specific to the designated Market Center
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * Provides top-of-file bid/ask updates for each registered Nasdaq market participant
     */
    MARKET_PARTICIPANT_BID_ASK_UPDATE_MESSAGE('U'),

    /**
     * Identifies a retail interest indication of the Bid, Ask or both for Nasdaq-listed securities
     */
    RETAIL_PRICE_INTEREST_INDICATOR_MESSAGE('N'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MARKET_WIDE_CIRCUIT_BREAKER_STATUS_MESSAGE('W'),

    /**
     * Indicates the anticipated IPO quotation release time of a security
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K');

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
