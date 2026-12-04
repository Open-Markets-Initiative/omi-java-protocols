package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies whether the security symbol is an IPO
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Ipo {

    /**
     * Not An Ipo Symbol
     */
    NOT_AN_IPO_SYMBOL('0'),

    /**
     * Ipo Symbol
     */
    IPO_SYMBOL('1');

    private static final Ipo[] BY_WIRE = new Ipo[256];

    static {
        for (Ipo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Ipo(char wire) {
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
    public static Ipo get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
