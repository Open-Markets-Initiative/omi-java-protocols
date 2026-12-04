package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.enums;

/**
 * Indicates that a trade covered in the original Trade Ticker has been cancelled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrdCancelFlag {

    /**
     * Cancelled
     */
    CANCELLED('Y'),

    /**
     * Not Cancelled
     */
    NOT_CANCELLED('N');

    private static final TrdCancelFlag[] BY_WIRE = new TrdCancelFlag[256];

    static {
        for (TrdCancelFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TrdCancelFlag(char wire) {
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
    public static TrdCancelFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
