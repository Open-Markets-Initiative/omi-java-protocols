package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums;

/**
 * Trade report type. Valid only for off-exchange trade reports, space otherwise.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReportType {

    /**
     * Block Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Large Portfolio Trade
     */
    LARGE_PORTFOLIO_TRADE('P'),

    /**
     * Large Principal Transaction
     */
    LARGE_PRINCIPAL_TRANSACTION('T'),

    /**
     * Trades With Price Improvement
     */
    TRADES_WITH_PRICE_IMPROVEMENT('S'),

    /**
     * Permitted Trade During Post Trading Hours Period
     */
    PERMITTED_TRADE_DURING_POST_TRADING_HOURS_PERIOD('L'),

    /**
     * Permitted Trade During Pre Trading Hours Period
     */
    PERMITTED_TRADE_DURING_PRE_TRADING_HOURS_PERIOD('M'),

    /**
     * Out Of Hours Trade
     */
    OUT_OF_HOURS_TRADE('E'),

    /**
     * Etf Trade Report For Unit Creations Or Redemptions
     */
    ETF_TRADE_REPORT_FOR_UNIT_CREATIONS_OR_REDEMPTIONS('F'),

    /**
     * Not Applicable On Exchange
     */
    NOT_APPLICABLE_ON_EXCHANGE(' ');

    private static final TradeReportType[] BY_WIRE = new TradeReportType[256];

    static {
        for (TradeReportType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeReportType(char wire) {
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
    public static TradeReportType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
