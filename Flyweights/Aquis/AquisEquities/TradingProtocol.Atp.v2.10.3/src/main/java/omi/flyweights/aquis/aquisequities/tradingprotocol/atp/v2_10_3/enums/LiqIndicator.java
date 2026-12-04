package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

/**
 * Liquidity indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiqIndicator {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY((short) 1),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY((short) 2),

    /**
     * Removed liquidity (hidden quantity)
     */
    REMOVED_LIQUIDITY_HIDDEN_QUANTITY((short) 3),

    /**
     * Auction (MaC)
     */
    AUCTION_MAC((short) 4),

    /**
     * Auction on Demand (AoD)
     */
    AUCTION_ON_DEMAND((short) 6);

    private static final LiqIndicator[] BY_WIRE = new LiqIndicator[256];

    static {
        for (LiqIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LiqIndicator(short wire) {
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
    public static LiqIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
