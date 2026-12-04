package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Trade related conditions, Cross trade indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradCond3 {

    /**
     * Trade Does Not Stem From A Cross Order
     */
    TRADE_DOES_NOT_STEM_FROM_A_CROSS_ORDER('0'),

    /**
     * Trade Stems From A Cross Order
     */
    TRADE_STEMS_FROM_A_CROSS_ORDER('1'),

    /**
     * Valuation Trade
     */
    VALUATION_TRADE('4');

    private static final TradCond3[] BY_WIRE = new TradCond3[256];

    static {
        for (TradCond3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradCond3(char wire) {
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
    public static TradCond3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
