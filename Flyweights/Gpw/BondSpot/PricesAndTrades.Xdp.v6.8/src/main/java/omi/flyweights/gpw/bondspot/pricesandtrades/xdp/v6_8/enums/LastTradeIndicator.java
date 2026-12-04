package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * Last trade at same price indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastTradeIndicator {

    /**
     * Not Last Of A Series Of Trade At The Same Price
     */
    NOT_LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE('0'),

    /**
     * Last Of A Series Of Trade At The Same Price And
     */
    LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE_AND('1');

    private static final LastTradeIndicator[] BY_WIRE = new LastTradeIndicator[256];

    static {
        for (LastTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastTradeIndicator(char wire) {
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
    public static LastTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
