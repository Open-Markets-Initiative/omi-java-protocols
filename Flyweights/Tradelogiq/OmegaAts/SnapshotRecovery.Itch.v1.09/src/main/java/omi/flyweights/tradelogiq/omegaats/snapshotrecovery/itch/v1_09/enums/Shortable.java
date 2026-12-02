package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums;

/**
 * Indicates the short status of a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Shortable {

    /**
     * short exempt
     */
    SHORT_EXEMPT('E'),

    /**
     * shortable
     */
    SHORTABLE('S'),

    /**
     * not shortable
     */
    NOT_SHORTABLE('N');

    private static final Shortable[] BY_WIRE = new Shortable[256];

    static {
        for (Shortable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Shortable(char wire) {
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
    public static Shortable get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
