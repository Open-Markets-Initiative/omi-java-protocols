package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * Indicates the expiration month and identifies the option as a Call or a Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationMonth {

    /**
     * JANUARY
     */
    JANUARY_CALL('A'),

    /**
     * JANUARY
     */
    JANUARY_PUT('M'),

    /**
     * FEBRUARY
     */
    FEBRUARY_CALL('B'),

    /**
     * FEBRUARY
     */
    FEBRUARY_PUT('N'),

    /**
     * MARCH
     */
    MARCH_CALL('C'),

    /**
     * MARCH
     */
    MARCH_PUT('O'),

    /**
     * APRIL
     */
    APRIL_CALL('D'),

    /**
     * APRIL
     */
    APRIL_PUT('P'),

    /**
     * MAY
     */
    MAY_CALL('E'),

    /**
     * MAY
     */
    MAY_PUT('Q'),

    /**
     * JUNE
     */
    JUNE_CALL('F'),

    /**
     * JUNE
     */
    JUNE_PUT('R'),

    /**
     * JULY
     */
    JULY_CALL('G'),

    /**
     * JULY
     */
    JULY_PUT('S'),

    /**
     * AUGUST
     */
    AUGUST_CALL('H'),

    /**
     * AUGUST
     */
    AUGUST_PUT('T'),

    /**
     * SEPTEMBER
     */
    SEPTEMBER_CALL('I'),

    /**
     * SEPTEMBER
     */
    SEPTEMBER_PUT('U'),

    /**
     * OCTOBER
     */
    OCTOBER_CALL('J'),

    /**
     * OCTOBER
     */
    OCTOBER_PUT('V'),

    /**
     * NOVEMBER
     */
    NOVEMBER_CALL('K'),

    /**
     * NOVEMBER
     */
    NOVEMBER_PUT('W'),

    /**
     * DECEMBER
     */
    DECEMBER_CALL('L'),

    /**
     * DECEMBER
     */
    DECEMBER_PUT('X');

    private static final ExpirationMonth[] BY_WIRE = new ExpirationMonth[256];

    static {
        for (ExpirationMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpirationMonth(char wire) {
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
    public static ExpirationMonth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
