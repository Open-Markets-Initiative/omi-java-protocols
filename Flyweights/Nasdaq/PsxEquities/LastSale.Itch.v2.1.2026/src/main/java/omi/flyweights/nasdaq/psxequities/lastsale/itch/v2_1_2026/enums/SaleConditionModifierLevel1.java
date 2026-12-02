package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums;

/**
 * Sale Condition Modifier Level 1 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel1 {

    /**
     * Proxy Price Settlement
     */
    PROXY_PRICE_SETTLEMENT('J'),

    /**
     * Regular Settlement
     */
    REGULAR_SETTLEMENT('@'),

    /**
     * Cash Settlement
     */
    CASH_SETTLEMENT('C'),

    /**
     * Next Day Settlement
     */
    NEXT_DAY_SETTLEMENT('N'),

    /**
     * Seller Settlement
     */
    SELLER_SETTLEMENT('R');

    private static final SaleConditionModifierLevel1[] BY_WIRE = new SaleConditionModifierLevel1[256];

    static {
        for (SaleConditionModifierLevel1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionModifierLevel1(char wire) {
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
    public static SaleConditionModifierLevel1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
