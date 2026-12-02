package omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.enums;

/**
 * Indicator for short-sell authorization.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortsellFlag {

    /**
     * Short Sell Allowed
     */
    SHORT_SELL_ALLOWED('Y'),

    /**
     * Short Sell Not Allowed
     */
    SHORT_SELL_NOT_ALLOWED('N');

    private static final ShortsellFlag[] BY_WIRE = new ShortsellFlag[256];

    static {
        for (ShortsellFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortsellFlag(char wire) {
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
    public static ShortsellFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
