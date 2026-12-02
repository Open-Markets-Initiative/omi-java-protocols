package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums;

/**
 * Delivery month for the contract
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AssociatedProductDeliveryMonth {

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

    private static final AssociatedProductDeliveryMonth[] BY_WIRE = new AssociatedProductDeliveryMonth[256];

    static {
        for (AssociatedProductDeliveryMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AssociatedProductDeliveryMonth(char wire) {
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
    public static AssociatedProductDeliveryMonth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
