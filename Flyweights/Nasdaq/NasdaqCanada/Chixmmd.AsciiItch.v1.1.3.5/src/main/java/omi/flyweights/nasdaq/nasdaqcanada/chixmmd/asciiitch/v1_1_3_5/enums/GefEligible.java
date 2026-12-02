package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums;

/**
 * Y = GEF Eligible, N = Not GEF Eligible
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GefEligible {

    /**
     * GEF Eligible
     */
    GEF_ELIGIBLE('Y'),

    /**
     * Not GEF Eligible
     */
    NOT_GEF_ELIGIBLE('N');

    private static final GefEligible[] BY_WIRE = new GefEligible[256];

    static {
        for (GefEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GefEligible(char wire) {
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
    public static GefEligible get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
