package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.enums;

/**
 * Indicates whether the price on this update is outside the Bats EBBO collar: O = Outside tolerance I = Inside tolerance - = Not specified
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OutsideTolerance {

    /**
     * Outside Tolerance
     */
    OUTSIDE_TOLERANCE('O'),

    /**
     * Inside Tolerance
     */
    INSIDE_TOLERANCE('I'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final OutsideTolerance[] BY_WIRE = new OutsideTolerance[256];

    static {
        for (OutsideTolerance value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OutsideTolerance(char wire) {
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
    public static OutsideTolerance get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
