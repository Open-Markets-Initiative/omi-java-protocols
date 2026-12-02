package omi.flyweights.biva.bivaequities.totalview.itch.v1_12.enums;

/**
 * Regular trade or unintentional self-cross
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIndicator {

    /**
     * Intentional Cross Trade
     */
    INTENTIONAL_CROSS_TRADE('C'),

    /**
     * Exceptional Cross Trade At Vwap
     */
    EXCEPTIONAL_CROSS_TRADE_AT_VWAP('E'),

    /**
     * Ipo Cross
     */
    IPO_CROSS('I'),

    /**
     * Regular Trade
     */
    REGULAR_TRADE('R'),

    /**
     * Unintentional Self Cross
     */
    UNINTENTIONAL_SELF_CROSS('U');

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
