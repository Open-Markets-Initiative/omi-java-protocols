package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * Market Data Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfMarketData {

    /**
     * Market Depth Messages On The Top 5 Bidsasks For The Type Of Trading Instruments Chosen
     */
    MARKET_DEPTH_MESSAGES_ON_THE_TOP_5_BIDSASKS_FOR_THE_TYPE_OF_TRADING_INSTRUMENTS_CHOSEN('Y'),

    /**
     * The Best Bidask Message
     */
    BEST('N'),

    /**
     * Trade Messages Without Quotes Or Market Depth Messages
     */
    TRADE('T'),

    /**
     * Price Improvement And Exposed Order Messages
     */
    PRICE_IMPROVEMENT_AND_EXPOSED_ORDER_MESSAGES('P'),

    /**
     * Market Depth Messages On The Top 5 And The Calculated Implied Best Limit
     */
    MARKET_DEPTH_MESSAGES_ON_THE_TOP_5_AND_THE_CALCULATED_IMPLIED_BEST_LIMIT('I'),

    /**
     * Quote Message On The First Level And The Calculated Implied Best Limit
     */
    QUOTE_MESSAGE_ON_THE_FIRST_LEVEL_AND_THE_CALCULATED_IMPLIED_BEST_LIMIT('G');

    private static final TypeOfMarketData[] BY_WIRE = new TypeOfMarketData[256];

    static {
        for (TypeOfMarketData value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfMarketData(char wire) {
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
    public static TypeOfMarketData get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
