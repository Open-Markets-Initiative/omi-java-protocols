package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums;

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
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * National Stock Exchange
     */
    NSE_INDIA('C'),

    /**
     * Finra Adf
     */
    FINRA_ADF('D'),

    /**
     * Market Independent Any Market That Opens First
     */
    MARKET_INDEPENDENT('E'),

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
    ISE('I'),

    /**
     * Edga Exchange Inc
     */
    EDGA('J'),

    /**
     * Edgx Exchange Inc
     */
    EDGX('K'),

    /**
     * Ltse
     */
    LTSE('L'),

    /**
     * Chicago Stock Exchange
     */
    CSE('M'),

    /**
     * Nyse Euronext
     */
    NYSE_EURONEXT('N'),

    /**
     * Nyse Arca Exchange
     */
    NYSE_ARCA('P'),

    /**
     * Nasdaq Omx Via Utp Feed
     */
    NASDAQ_OMX_UTP('Q'),

    /**
     * Nasdaq Omx Via Cta Feed
     */
    NASDAQ_OMX_CTA('T'),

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
    CBSX('W'),

    /**
     * Nasdaq Omx Phlx
     */
    NASDAQ_OMX_PHLX('X'),

    /**
     * Bats Y Exchange Inc
     */
    BATS_Y('Y'),

    /**
     * Bats Exchange Inc
     */
    BATS('Z');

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
