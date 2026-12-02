package omi.flyweights.lseg.turquoise.level2incremental.gtp.v24_4.enums;

/**
 * Type of the trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Regular (or Continuous) Trade
     */
    REGULAR((short) 0),

    /**
     * Auction Trade – Individual
     */
    AUCTION_TRADE((short) 2),

    /**
     * On-book Trade Cancellation
     */
    TRADE_CANCELLATION((short) 9);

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
