package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * The Template ID is for decoding the message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Security definitions describe an exchange’s products by name and trading parameters and associates those products with a product security ID.
     */
    SECURITY_DEFINITION_MESSAGE((short) 13),

    /**
     * The Current Market Refresh message contains a snapshot of the current market information for one security along with the quantities and volume types for that particular security.
     */
    CURRENT_MARKET_REFRESH_MESSAGE((short) 11),

    /**
     * The Market Data Refresh message contains a snapshot / refresh of the Current Market and Recap information (Last Sale, Last Sale Size, Open, High, Low, Previous Close Price) for one product.
     */
    MARKET_DATA_REFRESH_MESSAGE((short) 20),

    /**
     * The Current Market Update message contains real-time top of book market updates for a security.
     */
    CURRENT_MARKET_UPDATE_MESSAGE((short) 12),

    /**
     * The Recap Update message contains the latest Last Sale price, Last Sale size, Total Volume, Open price, High price, Low price, and Previous close price. It is sent as a result of a trade or cancel.
     */
    RECAP_UPDATE_MESSAGE((short) 21),

    /**
     * A Ticker message indicates that a trade or cancel has occurred.
     */
    TICKER_MESSAGE((short) 14),

    /**
     * The EOP message contains expected opening price and size information for a security.
     */
    EXPECTED_OPENING_PRICE_AND_SIZE_MESSAGE((short) 15),

    /**
     * Index value messages contain the values associated with a calculated index. They are transmitted when an index is calculated.
     */
    INDEX_VALUE_MESSAGE((short) 22),

    /**
     * Index value messages contain the values associated with a calculated index. They are transmitted when an index is calculated.
     */
    SETTLEMENT_VALUE_MESSAGE((short) 23),

    /**
     * Summary messages contain the end of session market data for each product.
     */
    SUMMARY_MESSAGE((short) 24),

    /**
     * Market Data Control messages mark the start and end of the end of session Summary and the end of session Settlement data transmissions.
     */
    MARKET_DATA_CONTROL_MESSAGE((short) 25),

    /**
     * This message contains only a standard header. The heartbeat will repeat at a regular interval
     */
    HEARTBEAT_MESSAGE((short) 16);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
