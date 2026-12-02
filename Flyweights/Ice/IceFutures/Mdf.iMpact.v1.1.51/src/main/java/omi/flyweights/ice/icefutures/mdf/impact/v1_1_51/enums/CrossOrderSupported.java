package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Indicates if Cross Order is supported in the market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossOrderSupported {

    /**
     * Cross Order Is Supported
     */
    YES('Y'),

    /**
     * Cross Order Is Not Supported
     */
    NO('N');

    private static final CrossOrderSupported[] BY_WIRE = new CrossOrderSupported[256];

    static {
        for (CrossOrderSupported value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossOrderSupported(char wire) {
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
    public static CrossOrderSupported get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
