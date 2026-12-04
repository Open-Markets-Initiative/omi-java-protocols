package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * Indicates if the execution should be reflected on time and sale displays and volume calculations.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Printable {

    /**
     * The execution should not be reflected on time and sale displays and volume calculations
     */
    NON_PRINTABLE('N'),

    /**
     * The execution should be reflected on time and sale displays and volume calculations
     */
    PRINTABLE('Y');

    private static final Printable[] BY_WIRE = new Printable[256];

    static {
        for (Printable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Printable(char wire) {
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
    public static Printable get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
