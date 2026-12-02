package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Used to signal key market or data feed control events
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Market data vendors should process this message to populate the Financial Status Indicator (required display field) and the Market Category (recommended display field) for Nasdaq-listed issues.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Nasdaq processes orders based on the most Reg SHO Restriction status value.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of the three market centers operated by Nasdaq.
     */
    OPERATIONAL_HALT_MESSAGE('h'),

    /**
     * PSX BBO will broadcast a real-time update every time that the exchange’s best bid and offer quote is updated during the trading day.
     */
    QUOTATION_MESSAGE('Q'),

    /**
     * This version of the Quotation message format will be used for Exchange Traded Managed Funds (NextShares). For this asset class, Nasdaq will support both Proxy Price and Net Asset Value (NAV) premium/discount amount for the best bid and offer.
     */
    NEXT_SHARES_QUOTATION_MESSAGE('A');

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
