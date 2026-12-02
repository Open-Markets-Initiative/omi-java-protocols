package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums;

/**
 * Identification of the transaction in the strategy (buy or sell of the underlying)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegRatioSign {

    /**
     * Buy Of The Underlying
     */
    BUY_OF_THE_UNDERLYING('+'),

    /**
     * Sell Of The Underlying
     */
    SELL_OF_THE_UNDERLYING('-');

    private static final LegRatioSign[] BY_WIRE = new LegRatioSign[256];

    static {
        for (LegRatioSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegRatioSign(char wire) {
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
    public static LegRatioSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
