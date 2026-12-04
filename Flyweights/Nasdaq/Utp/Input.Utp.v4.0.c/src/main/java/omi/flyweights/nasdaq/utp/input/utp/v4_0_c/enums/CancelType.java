package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * Trade Cancellation Type (C=Cancel, E=Error)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelType {

    /**
     * Cancel
     */
    CANCEL('C'),

    /**
     * Error
     */
    ERROR('E');

    private static final CancelType[] BY_WIRE = new CancelType[256];

    static {
        for (CancelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelType(char wire) {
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
    public static CancelType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
