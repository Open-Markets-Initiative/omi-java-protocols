package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * Provides for fragmentation of a message exceeding the maximum transmission unit
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContinuationIdentifier {

    /**
     * All of the message fits in one packet
     */
    STAND_ALONE_MESSAGE('0');

    private static final ContinuationIdentifier[] BY_WIRE = new ContinuationIdentifier[256];

    static {
        for (ContinuationIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContinuationIdentifier(char wire) {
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
    public static ContinuationIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
