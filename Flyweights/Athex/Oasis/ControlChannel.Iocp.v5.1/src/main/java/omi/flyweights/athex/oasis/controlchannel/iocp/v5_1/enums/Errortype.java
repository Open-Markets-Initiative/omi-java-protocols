package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * The error type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Errortype {

    /**
     * Systemic
     */
    SYSTEMIC('S'),

    /**
     * Transaction
     */
    TRANSACTION('T');

    private static final Errortype[] BY_WIRE = new Errortype[256];

    static {
        for (Errortype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Errortype(char wire) {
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
    public static Errortype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
