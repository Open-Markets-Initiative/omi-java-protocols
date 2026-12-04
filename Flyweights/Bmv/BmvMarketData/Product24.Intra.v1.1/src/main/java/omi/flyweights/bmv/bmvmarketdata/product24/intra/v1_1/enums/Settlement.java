package omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.enums;

/**
 * See the table of Settlement Type Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Settlement {

    /**
     * Same Day
     */
    SAME_DAY('M'),

    /**
     * 24 hours
     */
    TWENTY_FOUR_HOURS('2'),

    /**
     * 48 hours
     */
    FORTY_EIGHT_HOURS('4'),

    /**
     * 72 hours
     */
    SEVENTY_TWO_HOURS('7'),

    /**
     * 96 hours
     */
    NINETY_SIX_HOURS('9'),

    /**
     * 120 hours
     */
    ONE_HUNDRED_TWENTY_HOURS('1');

    private static final Settlement[] BY_WIRE = new Settlement[256];

    static {
        for (Settlement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Settlement(char wire) {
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
    public static Settlement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
