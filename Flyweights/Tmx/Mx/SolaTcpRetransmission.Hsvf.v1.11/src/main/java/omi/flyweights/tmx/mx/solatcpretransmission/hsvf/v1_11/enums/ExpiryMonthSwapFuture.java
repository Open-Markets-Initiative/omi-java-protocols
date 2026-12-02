package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums;

/**
 * Expiry month code of the swap future Refer to Month Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpiryMonthSwapFuture {

    /**
     * January
     */
    JANUARY('F'),

    /**
     * February
     */
    FEBRUARY('G'),

    /**
     * March
     */
    MARCH('H'),

    /**
     * April
     */
    APRIL('J'),

    /**
     * May
     */
    MAY('K'),

    /**
     * June
     */
    JUNE('M'),

    /**
     * July
     */
    JULY('N'),

    /**
     * August
     */
    AUGUST('Q'),

    /**
     * September
     */
    SEPTEMBER('U'),

    /**
     * October
     */
    OCTOBER('V'),

    /**
     * November
     */
    NOVEMBER('X'),

    /**
     * December
     */
    DECEMBER('Z');

    private static final ExpiryMonthSwapFuture[] BY_WIRE = new ExpiryMonthSwapFuture[256];

    static {
        for (ExpiryMonthSwapFuture value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpiryMonthSwapFuture(char wire) {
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
    public static ExpiryMonthSwapFuture get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
