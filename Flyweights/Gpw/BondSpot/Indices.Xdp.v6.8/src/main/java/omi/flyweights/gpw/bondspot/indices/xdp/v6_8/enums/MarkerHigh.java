package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Marker of the percentage change of the highest value of the index to the closing index value from the previous session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerHigh {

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

    private static final MarkerHigh[] BY_WIRE = new MarkerHigh[256];

    static {
        for (MarkerHigh value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarkerHigh(char wire) {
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
    public static MarkerHigh get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
