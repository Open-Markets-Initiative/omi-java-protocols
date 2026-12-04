package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Sequencing related conditions, Last of a series of trades at the same price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradCond2 {

    /**
     * Not Last Of A Series Of Trades At The Same Price
     */
    NOT_LAST_OF_A_SERIES_OF_TRADES_AT_THE_SAME_PRICE('0'),

    /**
     * Last Of A Series Of Trade At The Same Price
     */
    LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE('1');

    private static final TradCond2[] BY_WIRE = new TradCond2[256];

    static {
        for (TradCond2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradCond2(char wire) {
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
    public static TradCond2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
