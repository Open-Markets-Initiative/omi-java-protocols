package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Block Trading in the Pre-opening Market.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockTradingInThePreOpeningMarket {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final BlockTradingInThePreOpeningMarket[] BY_WIRE = new BlockTradingInThePreOpeningMarket[256];

    static {
        for (BlockTradingInThePreOpeningMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BlockTradingInThePreOpeningMarket(char wire) {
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
    public static BlockTradingInThePreOpeningMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
