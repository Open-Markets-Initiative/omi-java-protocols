package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums;

/**
 * CorrectedSaleCondition1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectedSaleCondition1 {

    /**
     * RegularTrade
     */
    REGULAR_TRADE('@');

    private static final CorrectedSaleCondition1[] BY_WIRE = new CorrectedSaleCondition1[256];

    static {
        for (CorrectedSaleCondition1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrectedSaleCondition1(char wire) {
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
    public static CorrectedSaleCondition1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
