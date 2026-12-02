package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Signals a market or data feed handler event
     */
    SYSTEM_EVENT('S'),

    /**
     * Disseminates stock directory info for all active symbols at start of trading day
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Indicates the current trading status of a security
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Indicates Rule 201 Reg SHO restriction status for a security
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * Net Order Imbalance Indicator for Opening, Closing, and Extended Trading crosses
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I'),

    /**
     * Indicates Nasdaq has completed its cross process for a specific security
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * Indicates the anticipated IPO quotation release time of a security
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K'),

    /**
     * Disseminated for DLCR securities once volatility test has passed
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
