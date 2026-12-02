package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums;

/**
 * Discretion peg type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DiscretionPegType {

    /**
     * Midpoint
     */
    MIDPOINT('M'),

    /**
     * No Peg
     */
    NO_PEG('N'),

    /**
     * Market
     */
    MARKET('P'),

    /**
     * Primary
     */
    PRIMARY('R'),

    /**
     * INAV Peg
     */
    INAV_PEG('I');

    private static final DiscretionPegType[] BY_WIRE = new DiscretionPegType[256];

    static {
        for (DiscretionPegType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DiscretionPegType(char wire) {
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
    public static DiscretionPegType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
