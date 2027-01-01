package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * TOI dissemination marker during TO index status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ToiDissemination {

    /**
     * Message 546 With Level 8 Is Sent
     */
    MESSAGE_546_WITH_LEVEL_8_IS_SENT('Y'),

    /**
     * Message 546 With Level 8 Is Not Sent
     */
    MESSAGE_546_WITH_LEVEL_8_IS_NOT_SENT('N');

    private static final ToiDissemination[] BY_WIRE = new ToiDissemination[256];

    static {
        for (ToiDissemination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ToiDissemination(char wire) {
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
    public static ToiDissemination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
