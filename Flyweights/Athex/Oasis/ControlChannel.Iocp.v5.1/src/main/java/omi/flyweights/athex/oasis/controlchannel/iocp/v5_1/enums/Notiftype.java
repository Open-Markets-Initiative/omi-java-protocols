package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * The notification type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Notiftype {

    /**
     * Systemic
     */
    SYSTEMIC('S'),

    /**
     * Transaction
     */
    TRANSACTION('T');

    private static final Notiftype[] BY_WIRE = new Notiftype[256];

    static {
        for (Notiftype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Notiftype(char wire) {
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
    public static Notiftype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
