package omi.flyweights.siac.opra.output.obi.v6_3_hft.enums;

/**
 * Indicates the expiration month and identifies the option as a Call or a Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationMonth {

    /**
     * January
     */
    CALL_OPTIONS_JANUARY('A'),

    /**
     * February
     */
    CALL_OPTIONS_FEBRUARY('B'),

    /**
     * March
     */
    CALL_OPTIONS_MARCH('C'),

    /**
     * April
     */
    CALL_OPTIONS_APRIL('D'),

    /**
     * May
     */
    CALL_OPTIONS_MAY('E'),

    /**
     * June
     */
    CALL_OPTIONS_JUNE('F'),

    /**
     * July
     */
    CALL_OPTIONS_JULY('G'),

    /**
     * August
     */
    CALL_OPTIONS_AUGUST('H'),

    /**
     * September
     */
    CALL_OPTIONS_SEPTEMBER('I'),

    /**
     * October
     */
    CALL_OPTIONS_OCTOBER('J'),

    /**
     * November
     */
    CALL_OPTIONS_NOVEMBER('K'),

    /**
     * December
     */
    CALL_OPTIONS_DECEMBER('L'),

    /**
     * January
     */
    PUT_OPTIONS_JANUARY('M'),

    /**
     * February
     */
    PUT_OPTIONS_FEBRUARY('N'),

    /**
     * March
     */
    PUT_OPTIONS_MARCH('O'),

    /**
     * April
     */
    PUT_OPTIONS_APRIL('P'),

    /**
     * May
     */
    PUT_OPTIONS_MAY('Q'),

    /**
     * June
     */
    PUT_OPTIONS_JUNE('R'),

    /**
     * July
     */
    PUT_OPTIONS_JULY('S'),

    /**
     * August
     */
    PUT_OPTIONS_AUGUST('T'),

    /**
     * September
     */
    PUT_OPTIONS_SEPTEMBER('U'),

    /**
     * October
     */
    PUT_OPTIONS_OCTOBER('V'),

    /**
     * November
     */
    PUT_OPTIONS_NOVEMBER('W'),

    /**
     * December
     */
    PUT_OPTIONS_DECEMBER('X');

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
