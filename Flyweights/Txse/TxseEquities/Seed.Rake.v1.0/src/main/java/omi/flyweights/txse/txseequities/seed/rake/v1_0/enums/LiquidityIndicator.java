package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Enum LiquidityIndicator. Added in 0.14.draft; absent in pre-0.14 senders, so it is a length-tolerant trailing field - present only when the frame extends past the preceding fields.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * Removed hidden liquidity.
     */
    REMOVED_HIDDEN_LIQUIDITY((byte) 0),

    /**
     * Removed displayed liquidity.
     */
    REMOVED_DISPLAYED_LIQUIDITY((byte) 1),

    /**
     * Added hidden liquidity.
     */
    ADDED_HIDDEN_LIQUIDITY((byte) 2),

    /**
     * Added displayed liquidity.
     */
    ADDED_DISPLAYED_LIQUIDITY((byte) 3),

    /**
     * Execution from an auction cross.
     */
    AUCTION((byte) 4);

    private static final LiquidityIndicator[] BY_WIRE = new LiquidityIndicator[256];

    static {
        for (LiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LiquidityIndicator(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LiquidityIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
