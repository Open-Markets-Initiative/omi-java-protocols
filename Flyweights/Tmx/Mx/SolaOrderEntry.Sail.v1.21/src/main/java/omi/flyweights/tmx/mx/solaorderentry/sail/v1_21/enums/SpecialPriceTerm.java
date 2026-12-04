package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * If included, must contain one of the following values: ‘ ’ = None S = Stop order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialPriceTerm {

    /**
     * None
     */
    NONE(' '),

    /**
     * Stop Order
     */
    STOP_ORDER('S');

    private static final SpecialPriceTerm[] BY_WIRE = new SpecialPriceTerm[256];

    static {
        for (SpecialPriceTerm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialPriceTerm(char wire) {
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
    public static SpecialPriceTerm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
