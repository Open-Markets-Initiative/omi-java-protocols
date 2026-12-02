package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.enums;

/**
 * H = Halted, L = Curb Trading (C1 Only), Q = Quote-Only, R = Opening Rotation, T = RTH Trading.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Curb Trading C 1 Only
     */
    CURB_TRADING_C1_ONLY('L'),

    /**
     * Quote Only
     */
    QUOTE_ONLY('Q'),

    /**
     * Opening Rotation
     */
    OPENING_ROTATION('R'),

    /**
     * Rth Trading
     */
    RTH_TRADING('T');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
