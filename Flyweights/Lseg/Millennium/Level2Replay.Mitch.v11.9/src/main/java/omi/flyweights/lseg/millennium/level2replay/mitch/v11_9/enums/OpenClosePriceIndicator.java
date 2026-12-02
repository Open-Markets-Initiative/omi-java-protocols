package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums;

/**
 * Defines the OpenClosePriceIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClosePriceIndicator {

    /**
     * Ut
     */
    UT('A'),

    /**
     * At
     */
    AT('B'),

    /**
     * Mid Of Bbo
     */
    MID_OF_BBO('C'),

    /**
     * Last At
     */
    LAST_AT('D'),

    /**
     * Last Ut
     */
    LAST_UT('E'),

    /**
     * Manual
     */
    MANUAL('F'),

    /**
     * Derived From Previous Close
     */
    DERIVED_FROM_PREVIOUS_CLOSE('I');

    private static final OpenClosePriceIndicator[] BY_WIRE = new OpenClosePriceIndicator[256];

    static {
        for (OpenClosePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenClosePriceIndicator(char wire) {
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
    public static OpenClosePriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
