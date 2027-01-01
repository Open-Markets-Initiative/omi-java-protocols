package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Marker for the percentage change of TOI in relation to the value of the closing index from the previous session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerPercentChangeToi {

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

    private static final MarkerPercentChangeToi[] BY_WIRE = new MarkerPercentChangeToi[256];

    static {
        for (MarkerPercentChangeToi value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarkerPercentChangeToi(char wire) {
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
    public static MarkerPercentChangeToi get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
