package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.enums;

/**
 * Security to be delisted.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TerminationFlag {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final TerminationFlag[] BY_WIRE = new TerminationFlag[256];

    static {
        for (TerminationFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TerminationFlag(char wire) {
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
    public static TerminationFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
