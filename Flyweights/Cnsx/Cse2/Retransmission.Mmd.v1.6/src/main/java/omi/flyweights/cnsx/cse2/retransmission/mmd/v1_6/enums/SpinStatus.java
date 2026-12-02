package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpinStatus {

    /**
     * The exchange acknowledges the spin request and retransmits the book over the same Tcp socket
     */
    SPIN_ACKNOWLEDGED('S'),

    /**
     * Sent once the book has been retransmitted, marking the end of the spin
     */
    END_OF_SPIN('E');

    private static final SpinStatus[] BY_WIRE = new SpinStatus[256];

    static {
        for (SpinStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpinStatus(char wire) {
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
    public static SpinStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
