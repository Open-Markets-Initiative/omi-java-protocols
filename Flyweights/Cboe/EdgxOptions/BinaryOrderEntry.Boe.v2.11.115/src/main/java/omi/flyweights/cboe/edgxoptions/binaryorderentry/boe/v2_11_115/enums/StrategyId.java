package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the StrategyId values.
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
     * Short stock interest
     */
    SHORT_STOCK_INTEREST('S'),

    /**
     * Jelly roll
     */
    JELLY_ROLL('J'),

    /**
     * CompressionForum
     */
    COMPRESSION_FORUM('F'),

    /**
     * BoxSpread
     */
    BOX_SPREAD('B'),

    /**
     * BoxSwap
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
