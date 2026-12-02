package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Indicates whether the trade added or removed liquidity. A = Added Liquidity R = Removed Liquidity C = Auction/Uncrossing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BaseLiquidityIndicat {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY('A'),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY('R'),

    /**
     * Auction/Uncrossing
     */
    AUCTION_UNCROSSING('C');

    private static final BaseLiquidityIndicat[] BY_WIRE = new BaseLiquidityIndicat[256];

    static {
        for (BaseLiquidityIndicat value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BaseLiquidityIndicat(char wire) {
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
    public static BaseLiquidityIndicat get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
