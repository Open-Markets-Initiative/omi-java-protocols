package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * + or - sign
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitialOrderPriceSign {

    /**
     * Positive
     */
    POSITIVE('+'),

    /**
     * Negative
     */
    NEGATIVE('-');

    private static final InitialOrderPriceSign[] BY_WIRE = new InitialOrderPriceSign[256];

    static {
        for (InitialOrderPriceSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InitialOrderPriceSign(char wire) {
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
    public static InitialOrderPriceSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
