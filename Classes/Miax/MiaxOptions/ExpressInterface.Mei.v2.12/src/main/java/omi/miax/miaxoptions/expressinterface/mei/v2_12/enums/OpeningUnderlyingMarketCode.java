package omi.miax.miaxoptions.expressinterface.mei.v2_12.enums;

import java.util.Optional;

/**
 * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningUnderlyingMarketCode {

    /**
     * Nyse Amex
     */
    NYSE_AMEX('A', "Nyse Amex"),

    /**
     * Nasdaq Omx Bx
     */
    NASDAQ_OMX_BX('B', "Nasdaq Omx Bx"),

    /**
     * National Stock Exchange
     */
    NATIONAL_STOCK_EXCHANGE('C', "National Stock Exchange"),

    /**
     * Finra Adf
     */
    FINRA_ADF('D', "Finra Adf"),

    /**
     * Market Independent Any Market That Opens First
     */
    MARKET_INDEPENDENT_ANY_MARKET_THAT_OPENS_FIRST('E', "Market Independent Any Market That Opens First"),

    /**
     * Txse
     */
    TXSE('F', "Txse"),

    /**
     * Miax Pearl Equities
     */
    MIAX_PEARL_EQUITIES('H', "Miax Pearl Equities"),

    /**
     * International Securities Exchange
     */
    INTERNATIONAL_SECURITIES_EXCHANGE('I', "International Securities Exchange"),

    /**
     * Edga Exchange Inc
     */
    EDGA_EXCHANGE_INC('J', "Edga Exchange Inc"),

    /**
     * Edgx Exchange Inc
     */
    EDGX_EXCHANGE_INC('K', "Edgx Exchange Inc"),

    /**
     * Ltse
     */
    LTSE('L', "Ltse"),

    /**
     * Chicago Stock Exchange
     */
    CHICAGO_STOCK_EXCHANGE('M', "Chicago Stock Exchange"),

    /**
     * Nyse Euronext
     */
    NYSE_EURONEXT('N', "Nyse Euronext"),

    /**
     * Nyse Arca Exchange
     */
    NYSE_ARCA_EXCHANGE('P', "Nyse Arca Exchange"),

    /**
     * Nasdaq Omx Via Utp Feed
     */
    NASDAQ_OMX_VIA_UTP_FEED('Q', "Nasdaq Omx Via Utp Feed"),

    /**
     * Nasdaq Omx Via Cta Feed
     */
    NASDAQ_OMX_VIA_CTA_FEED('T', "Nasdaq Omx Via Cta Feed"),

    /**
     * Memx
     */
    MEMX('U', "Memx"),

    /**
     * Iex
     */
    IEX('V', "Iex"),

    /**
     * Cboe Stock Exchange Cbsx
     */
    CBOE_STOCK_EXCHANGE_CBSX('W', "Cboe Stock Exchange Cbsx"),

    /**
     * Nasdaq Omx Phlx
     */
    NASDAQ_OMX_PHLX('X', "Nasdaq Omx Phlx"),

    /**
     * Bats Y Exchange Inc
     */
    BATS_Y_EXCHANGE_INC('Y', "Bats Y Exchange Inc"),

    /**
     * Bats Exchange Inc
     */
    BATS_EXCHANGE_INC('Z', "Bats Exchange Inc");

    private final char wire;

    private final String description;

    OpeningUnderlyingMarketCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<OpeningUnderlyingMarketCode> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NYSE_AMEX);
            case 'B' -> Optional.of(NASDAQ_OMX_BX);
            case 'C' -> Optional.of(NATIONAL_STOCK_EXCHANGE);
            case 'D' -> Optional.of(FINRA_ADF);
            case 'E' -> Optional.of(MARKET_INDEPENDENT_ANY_MARKET_THAT_OPENS_FIRST);
            case 'F' -> Optional.of(TXSE);
            case 'H' -> Optional.of(MIAX_PEARL_EQUITIES);
            case 'I' -> Optional.of(INTERNATIONAL_SECURITIES_EXCHANGE);
            case 'J' -> Optional.of(EDGA_EXCHANGE_INC);
            case 'K' -> Optional.of(EDGX_EXCHANGE_INC);
            case 'L' -> Optional.of(LTSE);
            case 'M' -> Optional.of(CHICAGO_STOCK_EXCHANGE);
            case 'N' -> Optional.of(NYSE_EURONEXT);
            case 'P' -> Optional.of(NYSE_ARCA_EXCHANGE);
            case 'Q' -> Optional.of(NASDAQ_OMX_VIA_UTP_FEED);
            case 'T' -> Optional.of(NASDAQ_OMX_VIA_CTA_FEED);
            case 'U' -> Optional.of(MEMX);
            case 'V' -> Optional.of(IEX);
            case 'W' -> Optional.of(CBOE_STOCK_EXCHANGE_CBSX);
            case 'X' -> Optional.of(NASDAQ_OMX_PHLX);
            case 'Y' -> Optional.of(BATS_Y_EXCHANGE_INC);
            case 'Z' -> Optional.of(BATS_EXCHANGE_INC);
            default -> Optional.empty();
        };
    }
}
