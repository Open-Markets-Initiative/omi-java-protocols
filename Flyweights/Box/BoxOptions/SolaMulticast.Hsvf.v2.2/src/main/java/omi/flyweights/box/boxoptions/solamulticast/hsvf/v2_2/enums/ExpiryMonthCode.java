package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums;

/**
 * Delivery month for the contract
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpiryMonthCode {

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

    private static final ExpiryMonthCode[] BY_WIRE = new ExpiryMonthCode[256];

    static {
        for (ExpiryMonthCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpiryMonthCode(char wire) {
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
    public static ExpiryMonthCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
