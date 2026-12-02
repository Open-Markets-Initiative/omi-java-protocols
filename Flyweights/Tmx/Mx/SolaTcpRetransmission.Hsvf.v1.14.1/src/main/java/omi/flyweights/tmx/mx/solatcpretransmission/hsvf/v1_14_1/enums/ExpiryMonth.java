package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * Option expiry month code Refer to Month Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpiryMonth {

    /**
     * January Call
     */
    JANUARY_CALL('A'),

    /**
     * February Call
     */
    FEBRUARY_CALL('B'),

    /**
     * March Call
     */
    MARCH_CALL('C'),

    /**
     * April Call
     */
    APRIL_CALL('D'),

    /**
     * May Call
     */
    MAY_CALL('E'),

    /**
     * June Call
     */
    JUNE_CALL('F'),

    /**
     * July Call
     */
    JULY_CALL('G'),

    /**
     * August Call
     */
    AUGUST_CALL('H'),

    /**
     * September Call
     */
    SEPTEMBER_CALL('I'),

    /**
     * October Call
     */
    OCTOBER_CALL('J'),

    /**
     * November Call
     */
    NOVEMBER_CALL('K'),

    /**
     * December Call
     */
    DECEMBER_CALL('L'),

    /**
     * January Put
     */
    JANUARY_PUT('M'),

    /**
     * February Put
     */
    FEBRUARY_PUT('N'),

    /**
     * March Put
     */
    MARCH_PUT('O'),

    /**
     * April Put
     */
    APRIL_PUT('P'),

    /**
     * May Put
     */
    MAY_PUT('Q'),

    /**
     * June Put
     */
    JUNE_PUT('R'),

    /**
     * July Put
     */
    JULY_PUT('S'),

    /**
     * August Put
     */
    AUGUST_PUT('T'),

    /**
     * September Put
     */
    SEPTEMBER_PUT('U'),

    /**
     * October Put
     */
    OCTOBER_PUT('V'),

    /**
     * November Put
     */
    NOVEMBER_PUT('W'),

    /**
     * December Put
     */
    DECEMBER_PUT('X');

    private static final ExpiryMonth[] BY_WIRE = new ExpiryMonth[256];

    static {
        for (ExpiryMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpiryMonth(char wire) {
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
    public static ExpiryMonth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
