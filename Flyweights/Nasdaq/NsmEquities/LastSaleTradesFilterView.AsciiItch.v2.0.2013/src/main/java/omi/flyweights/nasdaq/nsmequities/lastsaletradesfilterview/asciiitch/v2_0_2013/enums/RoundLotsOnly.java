package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.enums;

/**
 * Indicates if NASDAQ system limits order entry for issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoundLotsOnly {

    /**
     * NASDAQ OMX system only accepts round lots orders for this security.
     */
    ROUND_LOTS_ONLY('Y'),

    /**
     * NASDAQ OMX system does not have any order size restrictions for this security. Odd and mixed lot orders are allowed.
     */
    NO_RESTRICTIONS('N');

    private static final RoundLotsOnly[] BY_WIRE = new RoundLotsOnly[256];

    static {
        for (RoundLotsOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoundLotsOnly(char wire) {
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
    public static RoundLotsOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
