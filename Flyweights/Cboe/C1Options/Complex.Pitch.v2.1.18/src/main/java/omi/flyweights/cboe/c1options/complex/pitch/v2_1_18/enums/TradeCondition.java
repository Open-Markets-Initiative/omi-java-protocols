package omi.flyweights.cboe.c1options.complex.pitch.v2_1_18.enums;

/**
 * Options Only (byte not sent in Equities) (Space): Normal Trade S: Spread trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Complex to Complex Electronic Trade
     */
    COMPLEX_TO_COMPLEX_ELECTRONIC_TRADE('f'),

    /**
     * Complex Auction Trade
     */
    COMPLEX_AUCTION_TRADE('g'),

    /**
     * Complex Cross
     */
    COMPLEX_CROSS('h'),

    /**
     * Complex Electronic Trade Against Single
     */
    COMPLEX_ELECTRONIC_TRADE_AGAINST_SINGLE('j'),

    /**
     * Complex with Stock Options Auction Trade
     */
    COMPLEX_WITH_STOCK_OPTIONS_AUCTION_TRADE('k'),

    /**
     * Complex with Stock Electronic Trade
     */
    COMPLEX_WITH_STOCK_ELECTRONIC_TRADE('n'),

    /**
     * Complex with Stock Cross
     */
    COMPLEX_WITH_STOCK_CROSS('o'),

    /**
     * Electronic Trade
     */
    ELECTRONIC_TRADE('I'),

    /**
     * Opening Trade
     */
    OPENING_TRADE('O');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
