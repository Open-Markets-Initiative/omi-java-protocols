package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * Marks a normal transmission, and is always blank on a heartbeat
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetransmissionIdentifier {

    /**
     * Used for normal transmission, and unchanged on a message sent for a recovery
     */
    NORMAL_TRANSMISSION('0');

    private static final RetransmissionIdentifier[] BY_WIRE = new RetransmissionIdentifier[256];

    static {
        for (RetransmissionIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetransmissionIdentifier(char wire) {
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
    public static RetransmissionIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
