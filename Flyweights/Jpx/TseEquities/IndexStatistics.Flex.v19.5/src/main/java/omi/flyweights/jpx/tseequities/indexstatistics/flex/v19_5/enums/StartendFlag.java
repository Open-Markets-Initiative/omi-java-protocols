package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the flag for identifying the distinction between start and end.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StartendFlag {

    /**
     * Control message (communication control).
     */
    START('1'),

    /**
     * Control message (communication control).
     */
    END('2'),

    /**
     * Control message (health check control).
     */
    NOT_APPLICABLE(' ');

    private static final StartendFlag[] BY_WIRE = new StartendFlag[256];

    static {
        for (StartendFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StartendFlag(char wire) {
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
    public static StartendFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
