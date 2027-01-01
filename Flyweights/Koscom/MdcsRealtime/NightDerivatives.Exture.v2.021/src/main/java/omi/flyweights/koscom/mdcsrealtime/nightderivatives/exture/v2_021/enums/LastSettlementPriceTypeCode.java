package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: Closing price of underlying asset 2: A price with calculation 3: No final settlement price 4: Special Quotation(SQ) 5: Closing price of underlying asset on a recent day (limited to equities) 6: Adj.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastSettlementPriceTypeCode {

    /**
     * Closing Price Of Underlying Asset
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET('1'),

    /**
     * A Price With Calculation
     */
    A_PRICE_WITH_CALCULATION('2'),

    /**
     * No Final Settlement Price
     */
    NO_FINAL_SETTLEMENT_PRICE('3'),

    /**
     * Special Quotation(SQ)
     */
    SPECIAL_QUOTATION('4'),

    /**
     * Closing price of underlying asset on a recent day (limited to equities)
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY('5'),

    /**
     * Adjusted closing price of underlying asset on a recent day (limited to equities)
     */
    ADJUSTED_CLOSING_PRICE_OF_UNDERLYING_ASSET_ON_A_RECENT_DAY('6');

    private static final LastSettlementPriceTypeCode[] BY_WIRE = new LastSettlementPriceTypeCode[256];

    static {
        for (LastSettlementPriceTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastSettlementPriceTypeCode(char wire) {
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
    public static LastSettlementPriceTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
