package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums;

/**
 * tradingCurrencyIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCurrencyIndicator {

    /**
     * Change_rate_not_applied_to_the_traded_price
     */
    CHANGE_RATE_NOT_APPLIED_TO_THE_TRADED_PRICE((short) 0),

    /**
     * Change_rate_applied_to_the_traded_price
     */
    CHANGE_RATE_APPLIED_TO_THE_TRADED_PRICE((short) 1),

    /**
     * tradingCurrencyIndicator
     */
    NO_VALUE((short) 255);

    private static final TradingCurrencyIndicator[] BY_WIRE = new TradingCurrencyIndicator[256];

    static {
        for (TradingCurrencyIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingCurrencyIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingCurrencyIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
