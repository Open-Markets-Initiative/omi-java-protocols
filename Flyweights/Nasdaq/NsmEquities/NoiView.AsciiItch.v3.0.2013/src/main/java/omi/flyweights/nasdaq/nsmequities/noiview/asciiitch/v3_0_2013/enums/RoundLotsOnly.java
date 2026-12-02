package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates if NASDAQ system limits order entry for issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoundLotsOnly {

    /**
     * Nasdaq Omx System Only Accepts Round Lots Orders For This Security
     */
    NASDAQ_OMX_SYSTEM_ONLY_ACCEPTS_ROUND_LOTS_ORDERS_FOR_THIS_SECURITY('Y'),

    /**
     * Nasdaq Omx System Does Not Have Any Order Size Restrictions For This Security
     */
    NASDAQ_OMX_SYSTEM_DOES_NOT_HAVE_ANY_ORDER_SIZE_RESTRICTIONS_FOR_THIS_SECURITY('N');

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
