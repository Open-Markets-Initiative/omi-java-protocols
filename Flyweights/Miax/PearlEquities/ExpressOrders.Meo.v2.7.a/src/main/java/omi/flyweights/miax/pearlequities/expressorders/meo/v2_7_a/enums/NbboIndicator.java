package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.enums;

/**
 * NBBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboIndicator {

    /**
     * Nbbo Setter
     */
    NBBO_SETTER('Y'),

    /**
     * Nbbo First Joiner
     */
    NBBO_FIRST_JOINER('F'),

    /**
     * Nbbo Setter With Size
     */
    NBBO_SETTER_WITH_SIZE('S'),

    /**
     * Nbbo First Joiner With Size
     */
    NBBO_FIRST_JOINER_WITH_SIZE('J'),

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
