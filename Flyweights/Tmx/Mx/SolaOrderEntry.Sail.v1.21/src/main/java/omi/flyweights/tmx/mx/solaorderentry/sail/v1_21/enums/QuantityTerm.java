package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantityTerm {

    /**
     * None
     */
    NONE(' '),

    /**
     * Disclosed
     */
    DISCLOSED('D'),

    /**
     * Minimum
     */
    MINIMUM('M');

    private static final QuantityTerm[] BY_WIRE = new QuantityTerm[256];

    static {
        for (QuantityTerm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuantityTerm(char wire) {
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
    public static QuantityTerm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
