package omi.flyweights.miax.pearlequities.expressorders.meo.v2_5.enums;

/**
 * NBBO Setter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboSetter {

    /**
     * Order Set New Nbbo
     */
    ORDER_SET_NEW_NBBO('Y'),

    /**
     * Order Did Not Set New Nbbo
     */
    ORDER_DID_NOT_SET_NEW_NBBO('N');

    private static final NbboSetter[] BY_WIRE = new NbboSetter[256];

    static {
        for (NbboSetter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NbboSetter(char wire) {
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
    public static NbboSetter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
