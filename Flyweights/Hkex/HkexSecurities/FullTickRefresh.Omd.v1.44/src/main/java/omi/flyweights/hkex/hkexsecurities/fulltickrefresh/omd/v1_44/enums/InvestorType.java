package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_44.enums;

/**
 * Investor type of a bond security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestorType {

    /**
     * Retail Investor
     */
    RETAIL_INVESTOR('R'),

    /**
     * Professional Investor
     */
    PROFESSIONAL_INVESTOR('P');

    private static final InvestorType[] BY_WIRE = new InvestorType[256];

    static {
        for (InvestorType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InvestorType(char wire) {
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
    public static InvestorType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
