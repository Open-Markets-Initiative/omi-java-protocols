package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Coupon Rate 2: Market Rate
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrincipalBaseRateOnBankHolidaysTypeCode {

    /**
     * Coupon Rate
     */
    COUPON_RATE('1'),

    /**
     * Market Rate
     */
    MARKET_RATE('2');

    private static final PrincipalBaseRateOnBankHolidaysTypeCode[] BY_WIRE = new PrincipalBaseRateOnBankHolidaysTypeCode[256];

    static {
        for (PrincipalBaseRateOnBankHolidaysTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrincipalBaseRateOnBankHolidaysTypeCode(char wire) {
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
    public static PrincipalBaseRateOnBankHolidaysTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
