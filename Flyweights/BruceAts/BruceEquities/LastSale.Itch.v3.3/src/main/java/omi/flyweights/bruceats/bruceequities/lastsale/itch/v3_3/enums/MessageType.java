package omi.flyweights.bruceats.bruceequities.lastsale.itch.v3_3.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The System Event message is used to communicate key market or data feed control events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading session, Bruce ATS disseminates stock directory messages for all active symbols in its trading system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Bruce ATS uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * For all exchange-listed issues, Bruce ATS relays the Reg SHO Short Sale Price Test Restricted Indicator message when it receives an update from the primary listing exchange.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * BLS will broadcast a real-time update every time that the system produces a trade during the trading day.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * BLS will broadcast a real-time update every time that the system cancels a trade during the trading day.
     */
    TRADE_CANCEL_MESSAGE('X');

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
