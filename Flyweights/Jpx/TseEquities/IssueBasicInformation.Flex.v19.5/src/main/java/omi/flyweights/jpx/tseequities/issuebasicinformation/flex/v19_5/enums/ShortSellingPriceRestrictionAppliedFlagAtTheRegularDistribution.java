package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the issue that applied the Short Selling Price Restriction at the regular distribution on the applicable business day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution {

    /**
     * The Issue That Short Selling Regulation Is Applied
     */
    THE_ISSUE_THAT_SHORT_SELLING_REGULATION_IS_APPLIED('1'),

    /**
     * The issue that Short Selling Regulation is NOT applied.
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution[] BY_WIRE = new ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution[256];

    static {
        for (ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution(char wire) {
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
    public static ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
