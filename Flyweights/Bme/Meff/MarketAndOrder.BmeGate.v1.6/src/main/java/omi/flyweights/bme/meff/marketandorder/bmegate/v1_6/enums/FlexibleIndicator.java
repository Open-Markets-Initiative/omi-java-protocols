package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Flexible Expiry Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FlexibleIndicator {

    /**
     * Flexible
     */
    FLEXIBLE('Y'),

    /**
     * Standard
     */
    STANDARD('N');

    private static final FlexibleIndicator[] BY_WIRE = new FlexibleIndicator[256];

    static {
        for (FlexibleIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FlexibleIndicator(char wire) {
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
    public static FlexibleIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
