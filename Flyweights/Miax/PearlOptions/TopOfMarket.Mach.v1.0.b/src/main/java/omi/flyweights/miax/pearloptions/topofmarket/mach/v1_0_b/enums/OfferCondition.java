package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums;

/**
 * Valid Values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferCondition {

    /**
     * Regular Eligible For Automatic Execution
     */
    REGULAR('A'),

    /**
     * Quote Contains Public Customer Interest Priority And Non Priority Customer Interest
     */
    QUOTE_CONTAINS_PUBLIC_CUSTOMER_INTEREST('B'),

    /**
     * Quote Is Not Firm On This Side
     */
    QUOTE_IS_NOT_FIRM('C'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('R'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T');

    private static final OfferCondition[] BY_WIRE = new OfferCondition[256];

    static {
        for (OfferCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OfferCondition(char wire) {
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
    public static OfferCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
