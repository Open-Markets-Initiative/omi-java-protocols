package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * Values: Y = Yes, stressed market is active. N = No, stressed market is not active
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StressedMarket {

    /**
     * Yes, stressed market is active
     */
    YES('Y'),

    /**
     * No, stressed market is not active
     */
    NO('N');

    private static final StressedMarket[] BY_WIRE = new StressedMarket[256];

    static {
        for (StressedMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StressedMarket(char wire) {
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
    public static StressedMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
