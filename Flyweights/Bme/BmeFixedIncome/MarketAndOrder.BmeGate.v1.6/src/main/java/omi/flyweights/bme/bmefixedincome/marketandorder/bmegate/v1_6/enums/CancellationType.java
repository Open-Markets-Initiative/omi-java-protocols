package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Cancellation mode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancellationType {

    /**
     * Standard
     */
    STANDARD('S'),

    /**
     * Panic
     */
    PANIC('P');

    private static final CancellationType[] BY_WIRE = new CancellationType[256];

    static {
        for (CancellationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancellationType(char wire) {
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
    public static CancellationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
