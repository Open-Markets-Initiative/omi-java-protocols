package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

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
     * At the start of each trading day, NASDAQ disseminates stock directory messages for all active symbols.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Denotes the Reg SHO Short Sale Price Test Restriction status for the issue at the time of the message dissemination.
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * NASDAQ disseminates NOII data in the minutes leading up to the NASDAQ Opening and Closing Crosses as well as the IPO/Halt Crosses.
     */
    NOII_MESSAGE('I'),

    /**
     * Cross Trade message indicates that NASDAQ has completed its cross process for a specific security.
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * Denotes the IPO release time for quotation and the IPO price for the issue.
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
