package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * Values: Y = Yes, trade occurred at the cross. N = No, trade occurred at continuous market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OccurredAtCross {

    /**
     * Yes, trade occurred at the cross
     */
    YES('Y'),

    /**
     * No, trade occurred at continuous market
     */
    NO('N');

    private static final OccurredAtCross[] BY_WIRE = new OccurredAtCross[256];

    static {
        for (OccurredAtCross value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OccurredAtCross(char wire) {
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
    public static OccurredAtCross get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
