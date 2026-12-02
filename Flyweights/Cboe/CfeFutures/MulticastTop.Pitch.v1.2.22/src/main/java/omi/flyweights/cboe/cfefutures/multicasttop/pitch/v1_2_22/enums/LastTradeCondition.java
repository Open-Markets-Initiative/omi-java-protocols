package omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.enums;

/**
 * Last Trade Condition Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastTradeCondition {

    /**
     * Normal Trade
     */
    NORMAL_TRADE(' '),

    /**
     * Opening Trade
     */
    OPENING_TRADE('O'),

    /**
     * Spread Trade
     */
    SPREAD_TRADE('S'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Ecrp Trade
     */
    ECRP_TRADE('E'),

    /**
     * Trade Break
     */
    TRADE_BREAK('X'),

    /**
     * Derived
     */
    DERIVED('D'),

    /**
     * Inter Market Spread Trade
     */
    INTER_MARKET_SPREAD_TRADE('I');

    private static final LastTradeCondition[] BY_WIRE = new LastTradeCondition[256];

    static {
        for (LastTradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastTradeCondition(char wire) {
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
    public static LastTradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
