package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * Symbol month of the underlying futures contract
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingSymbolMonth {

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

    private static final UnderlyingSymbolMonth[] BY_WIRE = new UnderlyingSymbolMonth[256];

    static {
        for (UnderlyingSymbolMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingSymbolMonth(char wire) {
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
    public static UnderlyingSymbolMonth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
