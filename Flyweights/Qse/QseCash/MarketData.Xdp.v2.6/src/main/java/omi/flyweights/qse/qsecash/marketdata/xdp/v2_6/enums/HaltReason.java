package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates the origin of halting for an instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Halted No Liquidity Provider
     */
    HALTED_NO_LIQUIDITY_PROVIDER('R'),

    /**
     * Opening Price Outside Collars
     */
    OPENING_PRICE_OUTSIDE_COLLARS('C'),

    /**
     * Manuel Halting By Market Operations
     */
    MANUEL_HALTING_BY_MARKET_OPERATIONS('M');

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltReason(char wire) {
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
    public static HaltReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
