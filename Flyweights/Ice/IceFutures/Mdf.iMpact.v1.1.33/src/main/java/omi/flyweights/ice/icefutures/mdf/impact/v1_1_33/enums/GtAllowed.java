package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * Indicates if GTC is allowed in the market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GtAllowed {

    /**
     * Gtc Allowed
     */
    YES('Y'),

    /**
     * Gtc Not Allowed
     */
    NO('N');

    private static final GtAllowed[] BY_WIRE = new GtAllowed[256];

    static {
        for (GtAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GtAllowed(char wire) {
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
    public static GtAllowed get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
