package omi.flyweights.siac.opra.input.obi.v5_0_i.enums;

/**
 * Expiration Month identifying Call or Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationMonth {

    /**
     * Call January
     */
    CALL_JANUARY('A'),

    /**
     * Call February
     */
    CALL_FEBRUARY('B'),

    /**
     * Call March
     */
    CALL_MARCH('C'),

    /**
     * Call April
     */
    CALL_APRIL('D'),

    /**
     * Call May
     */
    CALL_MAY('E'),

    /**
     * Call June
     */
    CALL_JUNE('F'),

    /**
     * Call July
     */
    CALL_JULY('G'),

    /**
     * Call August
     */
    CALL_AUGUST('H'),

    /**
     * Call September
     */
    CALL_SEPTEMBER('I'),

    /**
     * Call October
     */
    CALL_OCTOBER('J'),

    /**
     * Call November
     */
    CALL_NOVEMBER('K'),

    /**
     * Call December
     */
    CALL_DECEMBER('L'),

    /**
     * Put January
     */
    PUT_JANUARY('M'),

    /**
     * Put February
     */
    PUT_FEBRUARY('N'),

    /**
     * Put March
     */
    PUT_MARCH('O'),

    /**
     * Put April
     */
    PUT_APRIL('P'),

    /**
     * Put May
     */
    PUT_MAY('Q'),

    /**
     * Put June
     */
    PUT_JUNE('R'),

    /**
     * Put July
     */
    PUT_JULY('S'),

    /**
     * Put August
     */
    PUT_AUGUST('T'),

    /**
     * Put September
     */
    PUT_SEPTEMBER('U'),

    /**
     * Put October
     */
    PUT_OCTOBER('V'),

    /**
     * Put November
     */
    PUT_NOVEMBER('W'),

    /**
     * Put December
     */
    PUT_DECEMBER('X');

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
