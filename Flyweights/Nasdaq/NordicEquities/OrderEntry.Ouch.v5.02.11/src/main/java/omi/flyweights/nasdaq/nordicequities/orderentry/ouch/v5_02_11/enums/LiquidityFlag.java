package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * The type of trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Continuous Market Trade
     */
    CONTINUOUS_MARKET_TRADE('A'),

    /**
     * Auction Trade
     */
    AUCTION_TRADE('C'),

    /**
     * Auction On Demand Trade
     */
    AUCTION_ON_DEMAND_TRADE('P'),

    /**
     * Trading At Close Price
     */
    TRADING_AT_CLOSE_PRICE('G'),

    /**
     * Nordic Mid
     */
    NORDIC_MID('M'),

    /**
     * Pure Stream
     */
    PURE_STREAM('S'),

    /**
     * Auction Volume Discovery
     */
    AUCTION_VOLUME_DISCOVERY('V');

    private static final LiquidityFlag[] BY_WIRE = new LiquidityFlag[256];

    static {
        for (LiquidityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityFlag(char wire) {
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
    public static LiquidityFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
