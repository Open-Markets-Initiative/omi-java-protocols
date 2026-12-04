package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.enums;

/**
 * Indicator for short-sell authorization.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSellFlag {

    /**
     * Short Sell Allowed
     */
    SHORT_SELL_ALLOWED('Y'),

    /**
     * Short Sell Not Allowed
     */
    SHORT_SELL_NOT_ALLOWED('N');

    private static final ShortSellFlag[] BY_WIRE = new ShortSellFlag[256];

    static {
        for (ShortSellFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSellFlag(char wire) {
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
    public static ShortSellFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
