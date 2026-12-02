package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * System Event Messages is used to signal key market or data feed control events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Consolidated BBO will broadcast a real-time update every time the Consolidated BBO across Nasdaq owned and operated exchanges is updated throughout the trading day.
     */
    CONSOLIDATED_QUOTATION_MESSAGE('Q'),

    /**
     * Indicates a retail interest indication of the Bid, Ask or both the Bid and Ask for Nasdaq-listed securities. Populated for the Nasdaq Texas market only.
     */
    RETAIL_PRICE_IMPROVEMENT_MESSAGE('N'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community. The message originates from the Nasdaq market center system.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * Reg SHO Short Sale Price Test Restricted Indicator. Sends updates for the Nasdaq market only.
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * At the start of each trading day, Nasdaq disseminates stock directory messages for all active Nasdaq and non Nasdaq listed security symbols. The Stock Directory can be sent again during the trading day if any value changes.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels.
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Indicates the anticipated IPO quotation release time of a security. Populated for the Nasdaq market only.
     */
    IPO_QUOTING_PERIOD_UPDATE('K'),

    /**
     * The Exchange uses this message to indicate the current Operational Status of a security to the trading community, for the three market centers operated by Nasdaq.
     */
    OPERATIONAL_HALT_MESSAGE('h');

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
