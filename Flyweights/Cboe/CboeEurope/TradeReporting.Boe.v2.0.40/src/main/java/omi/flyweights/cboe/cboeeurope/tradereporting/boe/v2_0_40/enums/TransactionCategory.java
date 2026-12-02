package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Defines the TransactionCategory values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionCategory {

    /**
     * Regular Trade (aka Plain-Vanilla Trade)
     */
    REGULAR_TRADE('P'),

    /**
     * Portfolio Trade
     */
    PORTFOLIO_TRADE('O'),

    /**
     * Dark Trade
     */
    DARK_TRADE('D'),

    /**
     * Trade With Price Improvement (RPRI) (Deprecated for UK APA, only valid for EU APA with TradeTime set to a date before 2 March 2026.
     */
    TRADE_WITH_PRICE_IMPROVEMENT('R'),

    /**
     * Exchange For Physical (XFPH) (RTS 2 Non-equities only)
     */
    EXCHANGE_FOR_PHYSICAL('Y'),

    /**
     * Package Trade (TPAC) (RTS 2 Non-equities only)
     */
    PACKAGE_TRADE('Z');

    private static final TransactionCategory[] BY_WIRE = new TransactionCategory[256];

    static {
        for (TransactionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionCategory(char wire) {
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
    public static TransactionCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
