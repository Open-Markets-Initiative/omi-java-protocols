package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums;

/**
 * + or -. If peg type is set to N, specify +.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DiscretionPegDifferenceSign {

    /**
     * Positive peg difference
     */
    PLUS('+'),

    /**
     * Negative peg difference
     */
    MINUS('-');

    private static final DiscretionPegDifferenceSign[] BY_WIRE = new DiscretionPegDifferenceSign[256];

    static {
        for (DiscretionPegDifferenceSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DiscretionPegDifferenceSign(char wire) {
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
    public static DiscretionPegDifferenceSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
