package omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums;

/**
 * A numerical value from 0 to 4 indicating the number of decimal places that are set to zero.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnitFlag {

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
     * Spaces are set if the numerical part are set to spaces.
     */
    NO_NUMERICAL_VALUE(' ');

    private static final UnitFlag[] BY_WIRE = new UnitFlag[256];

    static {
        for (UnitFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnitFlag(char wire) {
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
    public static UnitFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
