package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.enums;

/**
 * Defines the ChangeReason values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeReason {

    /**
     * USER
     */
    USER('U'),

    /**
     * REPRICE
     */
    REPRICE('R'),

    /**
     * SUSPEND
     */
    SUSPEND('S'),

    /**
     * EXHAUSTED
     */
    EXHAUSTED('E');

    private static final ChangeReason[] BY_WIRE = new ChangeReason[256];

    static {
        for (ChangeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ChangeReason(char wire) {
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
    public static ChangeReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
