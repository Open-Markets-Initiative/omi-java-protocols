package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.enums;

/**
 * Indicates whether the security is eligible for ELO
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EloFlag {

    /**
     * Stock Directory: security is eligible for ELO. Add Order with MPID and Order Replace: order is ELO
     */
    ELO('Y'),

    /**
     * Stock Directory: security is not eligible for ELO. Add Order with MPID and Order Replace: order is not ELO
     */
    NON_ELO('N'),

    /**
     * Not available (Stock Directory only)
     */
    NOT_AVAILABLE(' ');

    private static final EloFlag[] BY_WIRE = new EloFlag[256];

    static {
        for (EloFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EloFlag(char wire) {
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
    public static EloFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
