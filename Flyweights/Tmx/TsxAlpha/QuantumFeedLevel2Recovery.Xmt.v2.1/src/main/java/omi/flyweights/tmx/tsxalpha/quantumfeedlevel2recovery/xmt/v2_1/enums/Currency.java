package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums;

/**
 * The Currency Associated With A Reported Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Currency {

    /**
     * Usd
     */
    USD('U'),

    /**
     * Cad
     */
    CAD('C');

    private static final Currency[] BY_WIRE = new Currency[256];

    static {
        for (Currency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Currency(char wire) {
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
    public static Currency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
