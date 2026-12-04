package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * In the Short Trade format, identifies the Sale Condition Category level associated with a trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionCategory {

    /**
     * Sale Condition Category Not Applicable
     */
    SALE_CONDITION_CATEGORY_NOT_APPLICABLE(' '),

    /**
     * Sale Condition Category 1
     */
    SALE_CONDITION_CATEGORY_1('1'),

    /**
     * Sale Condition Category 2
     */
    SALE_CONDITION_CATEGORY_2('2'),

    /**
     * Sale Condition Category 3
     */
    SALE_CONDITION_CATEGORY_3('3'),

    /**
     * Sale Condition Category 4
     */
    SALE_CONDITION_CATEGORY_4('4');

    private static final SaleConditionCategory[] BY_WIRE = new SaleConditionCategory[256];

    static {
        for (SaleConditionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionCategory(char wire) {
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
    public static SaleConditionCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
