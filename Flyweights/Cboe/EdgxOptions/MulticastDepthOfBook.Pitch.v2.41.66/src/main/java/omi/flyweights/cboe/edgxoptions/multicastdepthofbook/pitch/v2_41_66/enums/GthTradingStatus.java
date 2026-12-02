package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_66.enums;

/**
 * C1 Only. H = Halted, Q = Quote-Only, R = Opening Rotation, T = Trading.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GthTradingStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Quote Only
     */
    QUOTE_ONLY('Q'),

    /**
     * Opening Rotation
     */
    OPENING_ROTATION('R'),

    /**
     * Trading
     */
    TRADING('T');

    private static final GthTradingStatus[] BY_WIRE = new GthTradingStatus[256];

    static {
        for (GthTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GthTradingStatus(char wire) {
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
    public static GthTradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
