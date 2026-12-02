package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums;

/**
 * Liquidity indicator for this execution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added For The Passive Firm
     */
    ADDED_FOR_THE_PASSIVE_FIRM('A'),

    /**
     * Removed For The Aggressor
     */
    REMOVED_FOR_THE_AGGRESSOR('R'),

    /**
     * Uncross For Auction Executions
     */
    UNCROSS_FOR_AUCTION_EXECUTIONS('U');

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
