package omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.
     */
    LAST_QUOTE_MESSAGE((short) 109),

    /**
     * Trading statistics by trade.
     */
    BENCHMARK_TRADE_MESSAGE((short) 58),

    /**
     * Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session.
     */
    PRICE_LEADERBOARD_MESSAGE((short) 64),

    /**
     * Quotes composition analysis, full and first ten depth levels
     */
    TRADING_SNIPER_MESSAGE((short) 60),

    /**
     * Identify the deepest quotes depth for the national best bid and offer.
     */
    DEPTH_AT_BEST_PRICES_MESSAGE((short) 94);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
