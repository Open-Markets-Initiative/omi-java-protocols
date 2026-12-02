package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * N = No; Y = Yes. Default N (No)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GefEligible {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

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
