package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * The sale condition code level 3, Extended Hours Type, the extended trading hour sale condition from the Cts
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition3 {

    /**
     * FormT
     */
    FORM_T('T'),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' ');

    private static final SaleCondition3[] BY_WIRE = new SaleCondition3[256];

    static {
        for (SaleCondition3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleCondition3(char wire) {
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
    public static SaleCondition3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
