package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * The marker for the point change between the central spread and the last published index value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerDifferenceCentralSpread {

    /**
     * Increase
     */
    INCREASE('+'),

    /**
     * Decrease
     */
    DECREASE('-'),

    /**
     * No Change
     */
    NO_CHANGE(' ');

    private static final MarkerDifferenceCentralSpread[] BY_WIRE = new MarkerDifferenceCentralSpread[256];

    static {
        for (MarkerDifferenceCentralSpread value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarkerDifferenceCentralSpread(char wire) {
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
    public static MarkerDifferenceCentralSpread get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
