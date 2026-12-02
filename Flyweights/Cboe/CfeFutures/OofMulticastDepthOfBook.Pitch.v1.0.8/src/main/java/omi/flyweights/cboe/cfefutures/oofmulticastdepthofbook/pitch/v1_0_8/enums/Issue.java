package omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.enums;

/**
 * I = Indicative Settlement S = Initial Settlement R = Re-issued Settlement
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Issue {

    /**
     * Indicative Settlement
     */
    INDICATIVE_SETTLEMENT('I'),

    /**
     * Initial Settlement
     */
    INITIAL_SETTLEMENT('S'),

    /**
     * Reissued Settlement
     */
    REISSUED_SETTLEMENT('R');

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
