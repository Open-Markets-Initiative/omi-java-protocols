package omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums;

/**
 * optiqSegment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptiqSegmentOptional {

    /**
     * Equities
     */
    EQUITIES((short) 1),

    /**
     * Funds
     */
    FUNDS((short) 2),

    /**
     * Fixed_Income
     */
    FIXED_INCOME((short) 3),

    /**
     * Warrants_and_Certificates
     */
    WARRANTS_AND_CERTIFICATES((short) 4),

    /**
     * Bourse_de_Luxembourg
     */
    BOURSE_DE_LUXEMBOURG((short) 5),

    /**
     * Options
     */
    OPTIONS((short) 6),

    /**
     * Futures
     */
    FUTURES((short) 7),

    /**
     * Commodities
     */
    COMMODITIES((short) 8),

    /**
     * Indices
     */
    INDICES((short) 9),

    /**
     * Trade_Reporting_and_Publication
     */
    TRADE_REPORTING_AND_PUBLICATION((short) 10),

    /**
     * Block
     */
    BLOCK((short) 14),

    /**
     * Index_Derivatives
     */
    INDEX_DERIVATIVES((short) 11),

    /**
     * Equity_Derivatives
     */
    EQUITY_DERIVATIVES((short) 12),

    /**
     * Financial_Derivatives
     */
    FINANCIAL_DERIVATIVES((short) 13),

    /**
     * Forex
     */
    FOREX((short) 15),

    /**
     * IBF
     */
    IBF((short) 16),

    /**
     * Scottish_Stock_Exchange
     */
    SCOTTISH_STOCK_EXCHANGE((short) 25),

    /**
     * Cross_Segment_Derivatives
     */
    CROSS_SEGMENT_DERIVATIVES((short) 98),

    /**
     * Cross_Segment_Cash
     */
    CROSS_SEGMENT_CASH((short) 99),

    /**
     * optiqSegment
     */
    NO_VALUE((short) 255);

    private static final OptiqSegmentOptional[] BY_WIRE = new OptiqSegmentOptional[256];

    static {
        for (OptiqSegmentOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptiqSegmentOptional(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OptiqSegmentOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
