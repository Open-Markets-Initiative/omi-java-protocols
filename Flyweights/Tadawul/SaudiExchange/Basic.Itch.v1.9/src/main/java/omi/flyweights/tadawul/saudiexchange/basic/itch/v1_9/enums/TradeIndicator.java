package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums;

/**
 * See Table 18 - Trade Indicators.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIndicator {

    /**
     * Auto Match
     */
    AUTO_MATCH('A'),

    /**
     * Auto Match Small Trade
     */
    AUTO_MATCH_SMALL_TRADE('B'),

    /**
     * Non Crossing Off Market Trade
     */
    NON_CROSSING_OFF_MARKET_TRADE('P'),

    /**
     * Crossing Off Market Trade
     */
    CROSSING_OFF_MARKET_TRADE('p'),

    /**
     * Non Crossing Off Market Small Trade
     */
    NON_CROSSING_OFF_MARKET_SMALL_TRADE('S'),

    /**
     * Crossing Off Market Small Trade
     */
    CROSSING_OFF_MARKET_SMALL_TRADE('s'),

    /**
     * Non Crossing On Market Negotiated Deal
     */
    NON_CROSSING_ON_MARKET_NEGOTIATED_DEAL('O'),

    /**
     * Crossing On Market Negotiated Deal
     */
    CROSSING_ON_MARKET_NEGOTIATED_DEAL('o');

    private static final TradeIndicator[] BY_WIRE = new TradeIndicator[256];

    static {
        for (TradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeIndicator(char wire) {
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
    public static TradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
