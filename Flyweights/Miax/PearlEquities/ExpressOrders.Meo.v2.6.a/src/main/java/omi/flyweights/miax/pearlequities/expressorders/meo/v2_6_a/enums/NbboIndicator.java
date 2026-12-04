package omi.flyweights.miax.pearlequities.expressorders.meo.v2_6_a.enums;

/**
 * NBBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboIndicator {

    /**
     * Order Set New Nbbo
     */
    ORDER_SET_NEW_NBBO('Y'),

    /**
     * First Order To Set Mbbo Equal To Nbbo
     */
    FIRST_ORDER_TO_SET_MBBO_EQUAL_TO_NBBO('F'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final NbboIndicator[] BY_WIRE = new NbboIndicator[256];

    static {
        for (NbboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NbboIndicator(char wire) {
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
    public static NbboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
