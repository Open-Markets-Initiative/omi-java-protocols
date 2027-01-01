package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

/**
 * blockTradeCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockTradeCode {

    /**
     * Block_Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Regular_trade_or_Negotiated_deal
     */
    REGULAR_TRADE_OR_NEGOTIATED_DEAL('N'),

    /**
     * Undefined
     */
    UNDEFINED('-'),

    /**
     * blockTradeCode
     */
    NO_VALUE('0');

    private static final BlockTradeCode[] BY_WIRE = new BlockTradeCode[256];

    static {
        for (BlockTradeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BlockTradeCode(char wire) {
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
    public static BlockTradeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
