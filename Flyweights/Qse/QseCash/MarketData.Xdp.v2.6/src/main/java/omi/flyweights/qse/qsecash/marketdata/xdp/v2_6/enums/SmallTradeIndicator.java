package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SmallTradeIndicator {

    /**
     * Not A Small Trade
     */
    NOT_A_SMALL_TRADE('1'),

    /**
     * Small Trade
     */
    SMALL_TRADE('2');

    private static final SmallTradeIndicator[] BY_WIRE = new SmallTradeIndicator[256];

    static {
        for (SmallTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SmallTradeIndicator(char wire) {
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
    public static SmallTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
