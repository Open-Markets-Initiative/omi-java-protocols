package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2023.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Reflects the number of seconds past midnight that the Timestamp message was generated.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, Nasdaq disseminates stock directory messages for all active symbols in the Nasdaq execution system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * NASDAQ processes orders based on the most Reg SHO Restriction status value.
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * Nasdaq disseminates NOII data at 5-second intervals in the minutes leading up to the Nasdaq Opening and Closing Crosses as well as the IPO/Halt Crosses
     */
    NOII_MESSAGE('I'),

    /**
     * Cross Trade message indicates that Nasdaq has completed its cross process for a specific security. Nasdaq sends out a Cross Trade message for all active issues in the system following the Opening, Closing and EMC cross events. Firms may use the Cross Trade message to determine when the cross for each security has been completed.
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * Indicates the anticipated IPO quotation release time of a security.
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K'),

    /**
     * Disseminated only for Direct Listing with Capital Raise (DLCR) securities, once per second once the DLCR volatility test has successfully passed.
     */
    DIRECT_LISTING_WITH_CAPITAL_RAISE_MESSAGE('O');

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
