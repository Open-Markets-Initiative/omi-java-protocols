package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.enums;

/**
 * Security under supervision.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AttentionFlag {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final AttentionFlag[] BY_WIRE = new AttentionFlag[256];

    static {
        for (AttentionFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AttentionFlag(char wire) {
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
    public static AttentionFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
