package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * C - Closed, P - Preopen, L - Lockdown
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FixingStatus {

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Preopen
     */
    PREOPEN('P'),

    /**
     * Lockdown
     */
    LOCKDOWN('L');

    private static final FixingStatus[] BY_WIRE = new FixingStatus[256];

    static {
        for (FixingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FixingStatus(char wire) {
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
    public static FixingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
