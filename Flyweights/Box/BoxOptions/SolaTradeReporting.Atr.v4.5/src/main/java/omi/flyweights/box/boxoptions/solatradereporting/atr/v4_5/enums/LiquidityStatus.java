package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums;

/**
 * Possible values: ? : Unknown ’ ’: None M: Maker T: Taker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityStatus {

    /**
     * Maker
     */
    MAKER('M'),

    /**
     * Taker
     */
    TAKER('T');

    private static final LiquidityStatus[] BY_WIRE = new LiquidityStatus[256];

    static {
        for (LiquidityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityStatus(char wire) {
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
    public static LiquidityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
