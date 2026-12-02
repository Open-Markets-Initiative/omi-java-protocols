package omi.flyweights.a2x.a2xequities.rtmdf.amd.v1_3_2.enums;

/**
 * Code identifying type of trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * A trade against visible order quantity in the continuous trading order book
     */
    VISIBLE((short) 1),

    /**
     * A trade against hidden or reserve quantity in the continuous trading order book
     */
    HIDDEN_OR_RESERVE((short) 2),

    /**
     * Market at Close (MaC) Trade
     */
    MARKET_AT_CLOSE_TRADE((short) 3),

    /**
     * Large In Scale (LIS) Cross Trade
     */
    LARGE_IN_SCALE_CROSS_TRADE((short) 4),

    /**
     * Benchmark Cross Trade
     */
    BENCHMARK_CROSS_TRADE((short) 5),

    /**
     * Auction on Demand (AoD) Trade
     */
    AUCTION_ON_DEMAND_TRADE((short) 6);

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeType(short wire) {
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
    public static TradeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
