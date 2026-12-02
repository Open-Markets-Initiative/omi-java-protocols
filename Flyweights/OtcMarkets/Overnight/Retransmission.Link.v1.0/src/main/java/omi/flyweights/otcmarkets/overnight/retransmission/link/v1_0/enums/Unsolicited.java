package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * "Y" = Unsolicited, "N" = Not Unsolicited.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Unsolicited {

    /**
     * Unsolicited.
     */
    UNSOLICITED('Y'),

    /**
     * Not Unsolicited.
     */
    NOT_UNSOLICITED('N');

    private static final Unsolicited[] BY_WIRE = new Unsolicited[256];

    static {
        for (Unsolicited value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Unsolicited(char wire) {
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
    public static Unsolicited get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
