package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Position Effect of allocation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocPositionEffect {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C');

    private static final AllocPositionEffect[] BY_WIRE = new AllocPositionEffect[256];

    static {
        for (AllocPositionEffect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocPositionEffect(char wire) {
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
    public static AllocPositionEffect get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
