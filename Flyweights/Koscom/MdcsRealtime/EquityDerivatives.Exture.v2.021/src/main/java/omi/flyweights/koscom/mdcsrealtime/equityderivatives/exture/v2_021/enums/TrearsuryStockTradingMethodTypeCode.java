package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrearsuryStockTradingMethodTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Treasury Stocks In General
     */
    TREASURY_STOCKS_IN_GENERAL('1'),

    /**
     * Treasury Stocks Including Bank Of Korea
     */
    TREASURY_STOCKS_INCLUDING_BANK_OF_KOREA('2'),

    /**
     * Treasury Stocks Including Government
     */
    TREASURY_STOCKS_INCLUDING_GOVERNMENT('3');

    private static final TrearsuryStockTradingMethodTypeCode[] BY_WIRE = new TrearsuryStockTradingMethodTypeCode[256];

    static {
        for (TrearsuryStockTradingMethodTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TrearsuryStockTradingMethodTypeCode(char wire) {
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
    public static TrearsuryStockTradingMethodTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
