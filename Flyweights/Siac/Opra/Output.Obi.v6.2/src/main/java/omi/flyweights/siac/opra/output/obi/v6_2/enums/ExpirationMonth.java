package omi.flyweights.siac.opra.output.obi.v6_2.enums;

/**
 * Indicates the expiration month and identifies the option as a Call or a Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationMonth {

    /**
     * January
     */
    JANUARY_CALL('A'),

    /**
     * January
     */
    JANUARY_PUT('M'),

    /**
     * February
     */
    FEBRUARY_CALL('B'),

    /**
     * February
     */
    FEBRUARY_PUT('N'),

    /**
     * March
     */
    MARCH_CALL('C'),

    /**
     * March
     */
    MARCH_PUT('O'),

    /**
     * April
     */
    APRIL_CALL('D'),

    /**
     * April
     */
    APRIL_PUT('P'),

    /**
     * May
     */
    MAY_CALL('E'),

    /**
     * May
     */
    MAY_PUT('Q'),

    /**
     * June
     */
    JUNE_CALL('F'),

    /**
     * June
     */
    JUNE_PUT('R'),

    /**
     * July
     */
    JULY_CALL('G'),

    /**
     * July
     */
    JULY_PUT('S'),

    /**
     * August
     */
    AUGUST_CALL('H'),

    /**
     * August
     */
    AUGUST_PUT('T'),

    /**
     * September
     */
    SEPTEMBER_CALL('I'),

    /**
     * September
     */
    SEPTEMBER_PUT('U'),

    /**
     * October
     */
    OCTOBER_CALL('J'),

    /**
     * October
     */
    OCTOBER_PUT('V'),

    /**
     * November
     */
    NOVEMBER_CALL('K'),

    /**
     * November
     */
    NOVEMBER_PUT('W'),

    /**
     * December
     */
    DECEMBER_CALL('L'),

    /**
     * December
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
