package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * Symbol of the variation of the price versus the previous (traded or reference) price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive Rising
     */
    POSITIVE_RISING('+'),

    /**
     * Negative Falling
     */
    NEGATIVE_FALLING('-'),

    /**
     * No Variation Unchanged Or Data Field Not Significant Used For Trade Cancellation
     */
    NO_VARIATION_UNCHANGED_OR_DATA_FIELD_NOT_SIGNIFICANT_USED_FOR_TRADE_CANCELLATION('0');

    private static final TickDirection[] BY_WIRE = new TickDirection[256];

    static {
        for (TickDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickDirection(char wire) {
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
    public static TickDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
