package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetransmissionStatus {

    /**
     * Retransmission will follow as requested
     */
    RETRANSMISSION_WILL_FOLLOW('Y'),

    /**
     * Request ignored
     */
    REQUEST_IGNORED('N');

    private static final RetransmissionStatus[] BY_WIRE = new RetransmissionStatus[256];

    static {
        for (RetransmissionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetransmissionStatus(char wire) {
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
    public static RetransmissionStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
