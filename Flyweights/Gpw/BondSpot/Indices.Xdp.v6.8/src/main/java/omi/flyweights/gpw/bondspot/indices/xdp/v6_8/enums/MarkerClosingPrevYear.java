package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Marker of the percentage change of the closing value of the index to its value at the end of the previous year
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerClosingPrevYear {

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

    private static final MarkerClosingPrevYear[] BY_WIRE = new MarkerClosingPrevYear[256];

    static {
        for (MarkerClosingPrevYear value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarkerClosingPrevYear(char wire) {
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
    public static MarkerClosingPrevYear get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
