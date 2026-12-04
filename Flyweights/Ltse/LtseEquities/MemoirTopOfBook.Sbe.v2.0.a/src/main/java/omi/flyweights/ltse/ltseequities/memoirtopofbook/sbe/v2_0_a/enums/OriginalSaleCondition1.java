package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums;

/**
 * OriginalSaleCondition1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalSaleCondition1 {

    /**
     * RegularTrade
     */
    REGULAR_TRADE('@');

    private static final OriginalSaleCondition1[] BY_WIRE = new OriginalSaleCondition1[256];

    static {
        for (OriginalSaleCondition1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalSaleCondition1(char wire) {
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
    public static OriginalSaleCondition1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
