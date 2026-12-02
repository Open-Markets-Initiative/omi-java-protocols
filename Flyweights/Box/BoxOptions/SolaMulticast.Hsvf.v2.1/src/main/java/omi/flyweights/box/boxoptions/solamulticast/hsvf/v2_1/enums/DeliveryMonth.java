package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums;

/**
 * Delivery month code of the leg of the Complex Order Instrument expiring first
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeliveryMonth {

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
    NOVEMBER_PUT('W');

    private static final DeliveryMonth[] BY_WIRE = new DeliveryMonth[256];

    static {
        for (DeliveryMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeliveryMonth(char wire) {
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
    public static DeliveryMonth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
