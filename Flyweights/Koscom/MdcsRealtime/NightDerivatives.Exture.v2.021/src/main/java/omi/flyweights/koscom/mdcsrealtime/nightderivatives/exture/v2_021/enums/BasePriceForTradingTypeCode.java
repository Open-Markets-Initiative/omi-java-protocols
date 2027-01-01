package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePriceForTradingTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Regular Price
     */
    REGULAR_PRICE('1'),

    /**
     * Price Change With No Trade
     */
    PRICE_CHANGE_WITH_NO_TRADE('2'),

    /**
     * Theoretical Price
     */
    THEORETICAL_PRICE('3'),

    /**
     * Closing Price Of Underlying Asset
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET('4');

    private static final BasePriceForTradingTypeCode[] BY_WIRE = new BasePriceForTradingTypeCode[256];

    static {
        for (BasePriceForTradingTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BasePriceForTradingTypeCode(char wire) {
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
    public static BasePriceForTradingTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
