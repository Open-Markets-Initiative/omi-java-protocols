package omi.flyweights.asx.asxsecurities.trade.itch.v3_1.enums;

/**
 * Indicates if the execution should be included in trade tickers and volume calculations.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Printable {

    /**
     * include in trade tickers and volume calculations.
     */
    YES('Y'),

    /**
     * do not include in trade tickers and volume calculations
     */
    NO('N');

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
