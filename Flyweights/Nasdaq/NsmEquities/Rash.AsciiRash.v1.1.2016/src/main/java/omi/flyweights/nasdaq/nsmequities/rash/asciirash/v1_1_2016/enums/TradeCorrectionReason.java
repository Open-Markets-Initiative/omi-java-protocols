package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.enums;

/**
 * Trade correction reason.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCorrectionReason {

    /**
     * Adjusted to NAV; the only value currently allowed
     */
    ADJUSTED_TO_NAV('N');

    private static final TradeCorrectionReason[] BY_WIRE = new TradeCorrectionReason[256];

    static {
        for (TradeCorrectionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCorrectionReason(char wire) {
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
    public static TradeCorrectionReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
