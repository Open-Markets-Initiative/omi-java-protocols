package omi.flyweights.hkex.hkexsecurities.standardrefresh.omd.v1_47.enums;

/**
 * Indicator of whether previously released exchange news (identified by NewsType and NewsID) has been cancelled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelFlag {

    /**
     * Cancelled
     */
    CANCELLED('Y'),

    /**
     * Not Cancelled
     */
    NOT_CANCELLED('N');

    private static final CancelFlag[] BY_WIRE = new CancelFlag[256];

    static {
        for (CancelFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelFlag(char wire) {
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
    public static CancelFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
