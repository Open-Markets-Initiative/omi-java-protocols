package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * The net change direction for the tick value (since the last tick update).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive or zero net change (net gain)
     */
    POSITIVE('+'),

    /**
     * Negative net change (net loss)
     */
    NEGATIVE('-'),

    /**
     * No net change calculated
     */
    NO_NET_CHANGE_CALCULATED(' ');

    private static final TickDirection[] BY_WIRE = new TickDirection[256];

    static {
        for (TickDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickDirection(char wire) {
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
    public static TickDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
