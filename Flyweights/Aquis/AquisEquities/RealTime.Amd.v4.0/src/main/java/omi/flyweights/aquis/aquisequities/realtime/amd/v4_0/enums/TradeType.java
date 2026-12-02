package omi.flyweights.aquis.aquisequities.realtime.amd.v4_0.enums;

/**
 * Code identifying type of trade (see below)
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
     * Market at Close (MaC) trade
     */
    MARKET_AT_CLOSE_TRADE((short) 3),

    /**
     * LIS Cross trade
     */
    LIS_CROSS_TRADE((short) 4),

    /**
     * Benchmark Cross trade
     */
    BENCHMARK_CROSS_TRADE((short) 5),

    /**
     * Auction on Demand (AoD) trade
     */
    AUCTION_ON_DEMAND_TRADE((short) 6),

    /**
     * Aquis VWAP Match (AVM) trade
     */
    AQUIS_VWAP_MATCH_TRADE((short) 12);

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
