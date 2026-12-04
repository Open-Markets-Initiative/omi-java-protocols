package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * Indicates if the trade should be included in trade tickers and volume calculations. Values: N = non-printable, Y = printable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Printable {

    /**
     * non-printable
     */
    NON_PRINTABLE('N'),

    /**
     * printable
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
