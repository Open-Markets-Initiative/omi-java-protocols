package omi.euronext.optiq.streampro.sbe.v6_67.enums;

import java.util.Optional;

/**
 * optiqSegment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptiqSegmentOptional {

    /**
     * Equities
     */
    EQUITIES((short) 1, "Equities"),

    /**
     * Funds
     */
    FUNDS((short) 2, "Funds"),

    /**
     * Fixed_Income
     */
    FIXED_INCOME((short) 3, "Fixed_Income"),

    /**
     * Warrants_and_Certificates
     */
    WARRANTS_AND_CERTIFICATES((short) 4, "Warrants_and_Certificates"),

    /**
     * Bourse_de_Luxembourg
     */
    BOURSE_DE_LUXEMBOURG((short) 5, "Bourse_de_Luxembourg"),

    /**
     * Options
     */
    OPTIONS((short) 6, "Options"),

    /**
     * Futures
     */
    FUTURES((short) 7, "Futures"),

    /**
     * Commodities
     */
    COMMODITIES((short) 8, "Commodities"),

    /**
     * Indices
     */
    INDICES((short) 9, "Indices"),

    /**
     * Trade_Reporting_and_Publication
     */
    TRADE_REPORTING_AND_PUBLICATION((short) 10, "Trade_Reporting_and_Publication"),

    /**
     * Block
     */
    BLOCK((short) 14, "Block"),

    /**
     * Index_Derivatives
     */
    INDEX_DERIVATIVES((short) 11, "Index_Derivatives"),

    /**
     * Equity_Derivatives
     */
    EQUITY_DERIVATIVES((short) 12, "Equity_Derivatives"),

    /**
     * Financial_Derivatives
     */
    FINANCIAL_DERIVATIVES((short) 13, "Financial_Derivatives"),

    /**
     * Forex
     */
    FOREX((short) 15, "Forex"),

    /**
     * IBF
     */
    IBF((short) 16, "IBF"),

    /**
     * Scottish_Stock_Exchange
     */
    SCOTTISH_STOCK_EXCHANGE((short) 25, "Scottish_Stock_Exchange"),

    /**
     * Cross_Segment_Derivatives
     */
    CROSS_SEGMENT_DERIVATIVES((short) 98, "Cross_Segment_Derivatives"),

    /**
     * Cross_Segment_Cash
     */
    CROSS_SEGMENT_CASH((short) 99, "Cross_Segment_Cash"),

    /**
     * optiqSegment
     */
    NO_VALUE((short) 255, "optiqSegment");

    private final short wire;

    private final String description;

    OptiqSegmentOptional(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<OptiqSegmentOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EQUITIES);
            case 2 -> Optional.of(FUNDS);
            case 3 -> Optional.of(FIXED_INCOME);
            case 4 -> Optional.of(WARRANTS_AND_CERTIFICATES);
            case 5 -> Optional.of(BOURSE_DE_LUXEMBOURG);
            case 6 -> Optional.of(OPTIONS);
            case 7 -> Optional.of(FUTURES);
            case 8 -> Optional.of(COMMODITIES);
            case 9 -> Optional.of(INDICES);
            case 10 -> Optional.of(TRADE_REPORTING_AND_PUBLICATION);
            case 14 -> Optional.of(BLOCK);
            case 11 -> Optional.of(INDEX_DERIVATIVES);
            case 12 -> Optional.of(EQUITY_DERIVATIVES);
            case 13 -> Optional.of(FINANCIAL_DERIVATIVES);
            case 15 -> Optional.of(FOREX);
            case 16 -> Optional.of(IBF);
            case 25 -> Optional.of(SCOTTISH_STOCK_EXCHANGE);
            case 98 -> Optional.of(CROSS_SEGMENT_DERIVATIVES);
            case 99 -> Optional.of(CROSS_SEGMENT_CASH);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
