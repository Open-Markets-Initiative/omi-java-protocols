package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * L: Locked U: Unlocked
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TraderLockOut {

    /**
     * Locked
     */
    LOCKED('L'),

    /**
     * Unlocked
     */
    UNLOCKED('U');

    private static final TraderLockOut[] BY_WIRE = new TraderLockOut[256];

    static {
        for (TraderLockOut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TraderLockOut(char wire) {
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
    public static TraderLockOut get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
