package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.enums;

/**
 * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningUnderlyingMarketCode {

    /**
     * NYSE Amex
     */
    NYSE_AMEX('A'),

    /**
     * NASDAQ Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * National Stock Exchange
     */
    NATIONAL_STOCK_EXCHANGE('C'),

    /**
     * FINRA ADF
     */
    FINRA_ADF('D'),

    /**
     * Market Independent (Any market that opens first)
     */
    MARKET_INDEPENDENT('E'),

    /**
     * TXSE
     */
    TXSE('F'),

    /**
     * MIAX Pearl Equities
     */
    MIAX_PEARL_EQUITIES('H'),

    /**
     * International Securities Exchange
     */
    INTERNATIONAL_SECURITIES_EXCHANGE('I'),

    /**
     * EDGA Exchange, Inc.
     */
    EDGA_EXCHANGE_INC('J'),

    /**
     * EDGX Exchange, Inc.
     */
    EDGX_EXCHANGE_INC('K'),

    /**
     * LTSE
     */
    LTSE('L'),

    /**
     * Chicago Stock Exchange
     */
    CHICAGO_STOCK_EXCHANGE('M'),

    /**
     * NYSE Euronext
     */
    NYSE_EURONEXT('N'),

    /**
     * NYSE Arca Exchange
     */
    NYSE_ARCA_EXCHANGE('P'),

    /**
     * NASDAQ OMX (via UTP Feed)
     */
    NASDAQ_OMX_UTP('Q'),

    /**
     * NASDAQ OMX (via CTA Feed)
     */
    NASDAQ_OMX_CTA('T'),

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * IEX
     */
    IEX('V'),

    /**
     * CBOE Stock Exchange (CBSX)
     */
    CBOE_STOCK_EXCHANGE('W'),

    /**
     * NASDAQ OMX PHLX
     */
    NASDAQ_OMX_PHLX('X'),

    /**
     * BATS Y-Exchange, Inc.
     */
    BATS_Y_EXCHANGE_INC('Y'),

    /**
     * BATS Exchange Inc.
     */
    BATS_EXCHANGE_INC('Z');

    private static final OpeningUnderlyingMarketCode[] BY_WIRE = new OpeningUnderlyingMarketCode[256];

    static {
        for (OpeningUnderlyingMarketCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningUnderlyingMarketCode(char wire) {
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
    public static OpeningUnderlyingMarketCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
