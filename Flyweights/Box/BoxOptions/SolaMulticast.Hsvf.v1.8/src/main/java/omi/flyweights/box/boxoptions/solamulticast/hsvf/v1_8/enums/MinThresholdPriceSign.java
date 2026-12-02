package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums;

/**
 * + or - sign
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinThresholdPriceSign {

    /**
     * Positive
     */
    POSITIVE('+'),

    /**
     * Negative
     */
    NEGATIVE('-');

    private static final MinThresholdPriceSign[] BY_WIRE = new MinThresholdPriceSign[256];

    static {
        for (MinThresholdPriceSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MinThresholdPriceSign(char wire) {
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
    public static MinThresholdPriceSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
