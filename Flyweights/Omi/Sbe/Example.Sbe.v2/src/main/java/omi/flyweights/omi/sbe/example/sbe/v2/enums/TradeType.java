package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * tradeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * The venue publishes no trade type (US consolidated tapes: see saleConditions).
     */
    UNSPECIFIED((short) 0),

    /**
     * Matched on the exchange's order book (HKEX 0, Automatch normal, Public Trade Type space).
     */
    REGULAR((short) 1),

    /**
     * Matched on the order book between orders of one broker (HKEX 100, Automatch internalized, Y).
     */
    INTERNALIZED((short) 2),

    /**
     * Matched in an auction (HKEX 103, Auction trade, U).
     */
    AUCTION((short) 3),

    /**
     * An odd-lot trade (HKEX 102, Odd-lot trade, D).
     */
    ODD_LOT((short) 4),

    /**
     * Reported off-exchange trade, both sides one broker (HKEX 101, Direct off-exchange, X).
     */
    OFF_EXCHANGE_DIRECT((short) 5),

    /**
     * Reported off-exchange trade between two brokers (HKEX 22, Non-direct off-exchange, M).
     */
    OFF_EXCHANGE_NONDIRECT((short) 6),

    /**
     * An off-exchange trade of a previous day reported late (HKEX 4, Late trade, P).
     */
    LATE_OFF_EXCHANGE((short) 7),

    /**
     * A trade made overseas (HKEX 104, Overseas trade).
     */
    OVERSEAS((short) 8);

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
