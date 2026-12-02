package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Whether the order participates in trading at closing price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingAtClosingPriceValue {

    /**
     * Participate In Trading At Closing Price
     */
    PARTICIPATE_IN_TRADING_AT_CLOSING_PRICE('Y'),

    /**
     * Do Not Participate In Trading At Closing Price
     */
    DO_NOT_PARTICIPATE_IN_TRADING_AT_CLOSING_PRICE('N');

    private static final TradingAtClosingPriceValue[] BY_WIRE = new TradingAtClosingPriceValue[256];

    static {
        for (TradingAtClosingPriceValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingAtClosingPriceValue(char wire) {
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
    public static TradingAtClosingPriceValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
