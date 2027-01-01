package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums;

/**
 * Defines the AskPriceSign values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AskPriceSign {

    /**
     * Positive
     */
    POSITIVE('+'),

    /**
     * Negative
     */
    NEGATIVE('-');

    private static final AskPriceSign[] BY_WIRE = new AskPriceSign[256];

    static {
        for (AskPriceSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AskPriceSign(char wire) {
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
    public static AskPriceSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
