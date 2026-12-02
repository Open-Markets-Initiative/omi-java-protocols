package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.enums;

/**
 * Denotes the MWCB Level that was breached.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BreachedLevel {

    /**
     * Level 1
     */
    LEVEL_1('1'),

    /**
     * Level 2
     */
    LEVEL_2('2'),

    /**
     * Level 3
     */
    LEVEL_3('3');

    private static final BreachedLevel[] BY_WIRE = new BreachedLevel[256];

    static {
        for (BreachedLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BreachedLevel(char wire) {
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
    public static BreachedLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
