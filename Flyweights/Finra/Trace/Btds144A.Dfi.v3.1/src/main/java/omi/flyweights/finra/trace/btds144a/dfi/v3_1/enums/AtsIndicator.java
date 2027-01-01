package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Populated if the transaction being reported is an Ats execution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AtsIndicator {

    /**
     * Ats Trade
     */
    ATS_TRADE('Y'),

    /**
     * Not An Ats Trade
     */
    NOT_AN_ATS_TRADE(' ');

    private static final AtsIndicator[] BY_WIRE = new AtsIndicator[256];

    static {
        for (AtsIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AtsIndicator(char wire) {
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
    public static AtsIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
