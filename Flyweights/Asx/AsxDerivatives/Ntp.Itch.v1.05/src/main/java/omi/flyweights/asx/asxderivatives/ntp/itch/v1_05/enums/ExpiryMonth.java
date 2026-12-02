package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Month of expiry for futures contract types, zero otherwise.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpiryMonth {

    /**
     * Jan
     */
    JAN((short) 1),

    /**
     * Feb
     */
    FEB((short) 2),

    /**
     * Mar
     */
    MAR((short) 3),

    /**
     * Apr
     */
    APR((short) 4),

    /**
     * May
     */
    MAY((short) 5),

    /**
     * Jun
     */
    JUN((short) 6),

    /**
     * Jul
     */
    JUL((short) 7),

    /**
     * Aug
     */
    AUG((short) 8),

    /**
     * Sep
     */
    SEP((short) 9),

    /**
     * Oct
     */
    OCT((short) 10),

    /**
     * Nov
     */
    NOV((short) 11),

    /**
     * Dec
     */
    DEC((short) 12);

    private static final ExpiryMonth[] BY_WIRE = new ExpiryMonth[256];

    static {
        for (ExpiryMonth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExpiryMonth(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExpiryMonth get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
