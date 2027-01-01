package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GoodbyeReason {

    /**
     * Bad SesM Packet
     */
    BAD_SESM_PACKET('B'),

    /**
     * Timed out waiting for Login Packet
     */
    TIMED_OUT_WAITING_FOR_LOGIN_PACKET('L'),

    /**
     * Application terminating connection
     */
    APPLICATION_TERMINATING_CONNECTION('A');

    private static final GoodbyeReason[] BY_WIRE = new GoodbyeReason[256];

    static {
        for (GoodbyeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GoodbyeReason(char wire) {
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
    public static GoodbyeReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
