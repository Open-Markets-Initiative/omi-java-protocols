package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningUnderlyingMarketCode {

    /**
     * Nyse Amex
     */
    NYSE_AMEX('A'),

    /**
     * Nasdaq Omx Bx
     */
    NASDAQ_OMX_BX('B'),

    /**
     * National Stock Exchange
     */
    NATIONAL_STOCK_EXCHANGE('C'),

    /**
     * Finra Adf
     */
    FINRA_ADF('D'),

    /**
     * Market Independent Any Market That Opens First
     */
    MARKET_INDEPENDENT_ANY_MARKET_THAT_OPENS_FIRST('E'),

    /**
     * Txse
     */
    TXSE('F'),

    /**
     * Miax Pearl Equities
     */
    MIAX_PEARL_EQUITIES('H'),

    /**
     * International Securities Exchange
     */
    INTERNATIONAL_SECURITIES_EXCHANGE('I'),

    /**
     * Edga Exchange Inc
     */
    EDGA_EXCHANGE_INC('J'),

    /**
     * Edgx Exchange Inc
     */
    EDGX_EXCHANGE_INC('K'),

    /**
     * Ltse
     */
    LTSE('L'),

    /**
     * Chicago Stock Exchange
     */
    CHICAGO_STOCK_EXCHANGE('M'),

    /**
     * Nyse Euronext
     */
    NYSE_EURONEXT('N'),

    /**
     * Nyse Arca Exchange
     */
    NYSE_ARCA_EXCHANGE('P'),

    /**
     * Nasdaq Omx Via Utp Feed
     */
    NASDAQ_OMX_VIA_UTP_FEED('Q'),

    /**
     * Nasdaq Omx Via Cta Feed
     */
    NASDAQ_OMX_VIA_CTA_FEED('T'),

    /**
     * Memx
     */
    MEMX('U'),

    /**
     * Iex
     */
    IEX('V'),

    /**
     * Cboe Stock Exchange Cbsx
     */
    CBOE_STOCK_EXCHANGE_CBSX('W'),

    /**
     * Nasdaq Omx Phlx
     */
    NASDAQ_OMX_PHLX('X'),

    /**
     * Bats Y Exchange Inc
     */
    BATS_Y_EXCHANGE_INC('Y'),

    /**
     * Bats Exchange Inc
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
