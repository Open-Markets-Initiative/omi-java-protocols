package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums;

/**
 * Populated if the Statistic Type is 2 or 3.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningClosingPriceIndicator {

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
     * Previous Close
     */
    PREVIOUS_CLOSE('I');

    private static final OpeningClosingPriceIndicator[] BY_WIRE = new OpeningClosingPriceIndicator[256];

    static {
        for (OpeningClosingPriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningClosingPriceIndicator(char wire) {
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
    public static OpeningClosingPriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
