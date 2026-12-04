package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1.xmt.v2_2.enums;

/**
 * Ack Required Poss Dup
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AckRequiredPossDup {

    /**
     * None
     */
    UNUSED('0'),

    /**
     * Receiver needs to ack
     */
    ACK_REQUIRED('A'),

    /**
     * Possible duplicates
     */
    POSS_DUP('D');

    private static final AckRequiredPossDup[] BY_WIRE = new AckRequiredPossDup[256];

    static {
        for (AckRequiredPossDup value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AckRequiredPossDup(char wire) {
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
    public static AckRequiredPossDup get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
