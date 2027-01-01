package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Describes a second sale condition that is applicable to the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition4 {

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('W'),

    /**
     * Portfolio Trade
     */
    PORTFOLIO_TRADE('P'),

    /**
     * No Second Modifier Applicable
     */
    NO_SECOND_MODIFIER_APPLICABLE(' ');

    private static final SaleCondition4[] BY_WIRE = new SaleCondition4[256];

    static {
        for (SaleCondition4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleCondition4(char wire) {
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
    public static SaleCondition4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
