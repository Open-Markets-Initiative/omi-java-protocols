package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Used to declare when a strategy is used
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyId {

    /**
     * Conversion
     */
    CONVERSION('C'),

    /**
     * Reversal
     */
    REVERSAL('R'),

    /**
     * Merger
     */
    MERGER('M'),

    /**
     * Short Stock Interest
     */
    SHORT_STOCK_INTEREST('S'),

    /**
     * Jelly Roll
     */
    JELLY_ROLL('J'),

    /**
     * Compression Forum
     */
    COMPRESSION_FORUM('F'),

    /**
     * Box Spread
     */
    BOX_SPREAD('B'),

    /**
     * Box Swap
     */
    BOX_SWAP('A');

    private static final StrategyId[] BY_WIRE = new StrategyId[256];

    static {
        for (StrategyId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyId(char wire) {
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
    public static StrategyId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
