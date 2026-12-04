package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.enums;

/**
 * Request to mass cancel all complex liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexMassCancel {

    /**
     * Mass Cancel Complex E Quotes Only
     */
    MASS_CANCEL_COMPLEX_E_QUOTES_ONLY('Y'),

    /**
     * Do Not Mass Cancel Complex Liquidities
     */
    DO_NOT_MASS_CANCEL_COMPLEX_LIQUIDITIES('N');

    private static final ComplexMassCancel[] BY_WIRE = new ComplexMassCancel[256];

    static {
        for (ComplexMassCancel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplexMassCancel(char wire) {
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
    public static ComplexMassCancel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
