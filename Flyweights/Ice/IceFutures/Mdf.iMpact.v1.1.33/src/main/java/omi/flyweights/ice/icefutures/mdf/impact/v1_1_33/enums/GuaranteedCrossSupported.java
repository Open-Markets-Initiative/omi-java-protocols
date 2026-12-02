package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * Indicates if Guarantee Cross is supported in the market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GuaranteedCrossSupported {

    /**
     * Guaranteed Cross Supported
     */
    YES('Y'),

    /**
     * Guaranteed Cross Not Supported
     */
    NO('N');

    private static final GuaranteedCrossSupported[] BY_WIRE = new GuaranteedCrossSupported[256];

    static {
        for (GuaranteedCrossSupported value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GuaranteedCrossSupported(char wire) {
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
    public static GuaranteedCrossSupported get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
