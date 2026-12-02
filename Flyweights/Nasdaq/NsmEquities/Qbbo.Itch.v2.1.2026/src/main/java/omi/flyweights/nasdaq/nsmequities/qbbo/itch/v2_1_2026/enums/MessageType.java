package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The System Event message is used to signal key market or data feed control events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, Nasdaq disseminates stock directory messages for all active symbols in its market center system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Nasdaq introduced the Reg SHO Short Sale Price Test Restricted Indicator message format.
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_BREACH_MESSAGE('W'),

    /**
     * The Exchange uses this message to indicate the current Operational Status of a security to the trading community.
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * BBO products will broadcast a real-time update every time that the exchange's best bid and offer quote is updated during the trading day.
     */
    BBO_QUOTATION_MESSAGE('Q'),

    /**
     * Indicates a retail interest indication of the Bid, Ask or both the Bid and Ask for Nasdaq-listed securities.
     */
    PRICE_IMPROVEMENT_MESSAGE('N'),

    /**
     * Indicates the anticipated IPO quotation release time of a security.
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
