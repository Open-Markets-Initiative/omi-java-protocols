package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockTradingTypeCode {

    /**
     * Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures)
     */
    RELEVANT_TO_BLOCK_TRADING('Y'),

    /**
     * No relevant to block trading
     */
    NOT_RELEVANT_TO_BLOCK_TRADING('N');

    private static final BlockTradingTypeCode[] BY_WIRE = new BlockTradingTypeCode[256];

    static {
        for (BlockTradingTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BlockTradingTypeCode(char wire) {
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
    public static BlockTradingTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
