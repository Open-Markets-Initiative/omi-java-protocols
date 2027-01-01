package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskBondRedemptionTypeCode {

    /**
     * Maturity
     */
    MATURITY('1'),

    /**
     * Partially Redeemed
     */
    PARTIALLY_REDEEMED('2'),

    /**
     * Perpetual Bond
     */
    PERPETUAL_BOND('3');

    private static final RiskBondRedemptionTypeCode[] BY_WIRE = new RiskBondRedemptionTypeCode[256];

    static {
        for (RiskBondRedemptionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RiskBondRedemptionTypeCode(char wire) {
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
    public static RiskBondRedemptionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
