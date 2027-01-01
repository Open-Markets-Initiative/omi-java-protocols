package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Tick {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Upward
     */
    UPWARD('1'),

    /**
     * Downward
     */
    DOWNWARD('2'),

    /**
     * Unchanged Upward
     */
    UNCHANGED_UPWARD('3'),

    /**
     * Unchanged Downward
     */
    UNCHANGED_DOWNWARD('4');

    private static final Tick[] BY_WIRE = new Tick[256];

    static {
        for (Tick value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Tick(char wire) {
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
    public static Tick get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
