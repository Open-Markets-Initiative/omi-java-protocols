package omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums;

/**
 * Whether the foreign shares available value is positive or negative.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sign {

    /**
     * Positive
     */
    POSITIVE('+'),

    /**
     * The document prints an en dash; the one-byte Alpha field carries a hyphen-minus.
     */
    NEGATIVE('-');

    private static final Sign[] BY_WIRE = new Sign[256];

    static {
        for (Sign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Sign(char wire) {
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
    public static Sign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
