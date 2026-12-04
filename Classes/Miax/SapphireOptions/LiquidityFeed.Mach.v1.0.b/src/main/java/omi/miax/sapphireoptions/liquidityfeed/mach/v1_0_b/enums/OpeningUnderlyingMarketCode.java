package omi.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningUnderlyingMarketCode {

    /**
     * NYSE Amex
     */
    NYSE_AMEX('A', "NYSE Amex"),

    /**
     * NASDAQ Texas
     */
    NASDAQ_TEXAS('B', "NASDAQ Texas"),

    /**
     * National Stock Exchange
     */
    NATIONAL_STOCK_EXCHANGE('C', "National Stock Exchange"),

    /**
     * FINRA ADF
     */
    FINRA_ADF('D', "FINRA ADF"),

    /**
     * Market Independent (Any market that opens first)
     */
    MARKET_INDEPENDENT('E', "Market Independent (Any market that opens first)"),

    /**
     * TXSE
     */
    TXSE('F', "TXSE"),

    /**
     * MIAX Pearl Equities
     */
    MIAX_PEARL_EQUITIES('H', "MIAX Pearl Equities"),

    /**
     * International Securities Exchange
     */
    INTERNATIONAL_SECURITIES_EXCHANGE('I', "International Securities Exchange"),

    /**
     * EDGA Exchange, Inc.
     */
    EDGA_EXCHANGE_INC('J', "EDGA Exchange, Inc."),

    /**
     * EDGX Exchange, Inc.
     */
    EDGX_EXCHANGE_INC('K', "EDGX Exchange, Inc."),

    /**
     * LTSE
     */
    LTSE('L', "LTSE"),

    /**
     * Chicago Stock Exchange
     */
    CHICAGO_STOCK_EXCHANGE('M', "Chicago Stock Exchange"),

    /**
     * NYSE Euronext
     */
    NYSE_EURONEXT('N', "NYSE Euronext"),

    /**
     * NYSE Arca Exchange
     */
    NYSE_ARCA_EXCHANGE('P', "NYSE Arca Exchange"),

    /**
     * NASDAQ OMX (via UTP Feed)
     */
    NASDAQ_OMX_UTP('Q', "NASDAQ OMX (via UTP Feed)"),

    /**
     * NASDAQ OMX (via CTA Feed)
     */
    NASDAQ_OMX_CTA('T', "NASDAQ OMX (via CTA Feed)"),

    /**
     * MEMX
     */
    MEMX('U', "MEMX"),

    /**
     * IEX
     */
    IEX('V', "IEX"),

    /**
     * CBOE Stock Exchange (CBSX)
     */
    CBOE_STOCK_EXCHANGE('W', "CBOE Stock Exchange (CBSX)"),

    /**
     * NASDAQ OMX PHLX
     */
    NASDAQ_OMX_PHLX('X', "NASDAQ OMX PHLX"),

    /**
     * BATS Y-Exchange, Inc.
     */
    BATS_Y_EXCHANGE_INC('Y', "BATS Y-Exchange, Inc."),

    /**
     * BATS Exchange Inc.
     */
    BATS_EXCHANGE_INC('Z', "BATS Exchange Inc.");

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
            case 'B' -> Optional.of(NASDAQ_TEXAS);
            case 'C' -> Optional.of(NATIONAL_STOCK_EXCHANGE);
            case 'D' -> Optional.of(FINRA_ADF);
            case 'E' -> Optional.of(MARKET_INDEPENDENT);
            case 'F' -> Optional.of(TXSE);
            case 'H' -> Optional.of(MIAX_PEARL_EQUITIES);
            case 'I' -> Optional.of(INTERNATIONAL_SECURITIES_EXCHANGE);
            case 'J' -> Optional.of(EDGA_EXCHANGE_INC);
            case 'K' -> Optional.of(EDGX_EXCHANGE_INC);
            case 'L' -> Optional.of(LTSE);
            case 'M' -> Optional.of(CHICAGO_STOCK_EXCHANGE);
            case 'N' -> Optional.of(NYSE_EURONEXT);
            case 'P' -> Optional.of(NYSE_ARCA_EXCHANGE);
            case 'Q' -> Optional.of(NASDAQ_OMX_UTP);
            case 'T' -> Optional.of(NASDAQ_OMX_CTA);
            case 'U' -> Optional.of(MEMX);
            case 'V' -> Optional.of(IEX);
            case 'W' -> Optional.of(CBOE_STOCK_EXCHANGE);
            case 'X' -> Optional.of(NASDAQ_OMX_PHLX);
            case 'Y' -> Optional.of(BATS_Y_EXCHANGE_INC);
            case 'Z' -> Optional.of(BATS_EXCHANGE_INC);
            default -> Optional.empty();
        };
    }
}
