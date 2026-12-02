package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * Identifies the attribute type being referenced.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttributeType {

    /**
     * Previous Day Close
     */
    PREVIOUS_DAY_CLOSE('R'),

    /**
     * Close Price
     */
    CLOSE_PRICE('C'),

    /**
     * Etr Upper Limit Percentage
     */
    ETR_UPPER_LIMIT_PERCENTAGE('D'),

    /**
     * Etr Lower Limit Percentage
     */
    ETR_LOWER_LIMIT_PERCENTAGE('d'),

    /**
     * Aot Upper Limit Percentage
     */
    AOT_UPPER_LIMIT_PERCENTAGE('P'),

    /**
     * Aot Lower Limit Percentage
     */
    AOT_LOWER_LIMIT_PERCENTAGE('p'),

    /**
     * Aot Reference Price
     */
    AOT_REFERENCE_PRICE('A'),

    /**
     * Etr Reference Price
     */
    ETR_REFERENCE_PRICE('B');

    private static final AttributeType[] BY_WIRE = new AttributeType[256];

    static {
        for (AttributeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AttributeType(char wire) {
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
    public static AttributeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
