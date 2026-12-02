package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.enums;

/**
 * Indicates how control of trading session and sub-session transitions are performed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSesControlFlag {

    /**
     * Automatic Default
     */
    AUTOMATIC_DEFAULT('0'),

    /**
     * Manual Invalidates The Normal Schedule For The Day
     */
    MANUAL_INVALIDATES_THE_NORMAL_SCHEDULE_FOR_THE_DAY('1');

    private static final TradingSesControlFlag[] BY_WIRE = new TradingSesControlFlag[256];

    static {
        for (TradingSesControlFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSesControlFlag(char wire) {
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
    public static TradingSesControlFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
