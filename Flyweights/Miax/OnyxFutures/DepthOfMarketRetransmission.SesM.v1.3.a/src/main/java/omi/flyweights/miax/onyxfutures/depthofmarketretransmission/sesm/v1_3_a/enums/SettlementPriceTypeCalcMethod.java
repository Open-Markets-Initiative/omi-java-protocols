package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Actual or Theoretical Settlement Price Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementPriceTypeCalcMethod {

    /**
     * Actual
     */
    ACTUAL('A'),

    /**
     * Theoretical
     */
    THEORETICAL('T');

    private static final SettlementPriceTypeCalcMethod[] BY_WIRE = new SettlementPriceTypeCalcMethod[256];

    static {
        for (SettlementPriceTypeCalcMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementPriceTypeCalcMethod(char wire) {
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
    public static SettlementPriceTypeCalcMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
