package omi.flyweights.cboe.cfefutures.multicastdepthofbook.spin.v1_2_23.enums;

/**
 * Issue Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Issue {

    /**
     * Periodic Indicative Settlement
     */
    PERIODIC_INDICATIVE_SETTLEMENT('i'),

    /**
     * Indicative Settlement
     */
    INDICATIVE_SETTLEMENT('I'),

    /**
     * Initial Settlement
     */
    INITIAL_SETTLEMENT('S'),

    /**
     * Re Issued Settlement
     */
    RE_ISSUED_SETTLEMENT('R');

    private static final Issue[] BY_WIRE = new Issue[256];

    static {
        for (Issue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Issue(char wire) {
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
    public static Issue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
