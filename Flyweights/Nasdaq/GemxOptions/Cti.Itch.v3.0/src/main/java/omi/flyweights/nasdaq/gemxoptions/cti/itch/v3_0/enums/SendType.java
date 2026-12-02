package omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.enums;

/**
 * S = Send (original transmission), P = Possible duplicate (unsolicited retransmission)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SendType {

    /**
     * Send (original transmission)
     */
    SEND('S'),

    /**
     * Possible duplicate (unsolicited retransmission)
     */
    POSSIBLE_DUPLICATE('P');

    private static final SendType[] BY_WIRE = new SendType[256];

    static {
        for (SendType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SendType(char wire) {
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
    public static SendType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
