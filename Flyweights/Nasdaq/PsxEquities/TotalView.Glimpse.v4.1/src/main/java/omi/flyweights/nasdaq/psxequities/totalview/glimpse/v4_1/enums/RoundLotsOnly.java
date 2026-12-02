package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v4_1.enums;

/**
 * Indicates if NASDAQ or PSX system limits order entry for issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoundLotsOnly {

    /**
     * only round lots are accepted in this stock
     */
    ONLY_ROUND_LOTS_ARE_ACCEPTED('Y'),

    /**
     * odd/mixed lots are allowed
     */
    ODD_AND_MIXED_LOTS_ARE_ALLOWED('N');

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
