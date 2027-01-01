package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums;

/**
 * Indicates that this is the lot size unit flag.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LotSizeUnitFlag {

    /**
     * All the decimal places are valid.
     */
    TO_THE_FOURTH_DECIMAL_PLACE('0'),

    /**
     * The fourth decimal place is always zero.
     */
    TO_THE_THIRD_DECIMAL_PLACE('1'),

    /**
     * The third and fourth decimal places are always zero.
     */
    TO_THE_SECOND_DECIMAL_PLACE('2'),

    /**
     * The second, third and fourth decimal places are always zero.
     */
    TO_THE_FIRST_DECIMAL_PLACE('3'),

    /**
     * All the decimal places are zero.
     */
    NO_DECIMAL_PLACES('4'),

    /**
     * A space is set for a trading halt and a release from trading halt.
     */
    NO_NUMERICAL_VALUE(' ');

    private static final LotSizeUnitFlag[] BY_WIRE = new LotSizeUnitFlag[256];

    static {
        for (LotSizeUnitFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LotSizeUnitFlag(char wire) {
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
    public static LotSizeUnitFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
