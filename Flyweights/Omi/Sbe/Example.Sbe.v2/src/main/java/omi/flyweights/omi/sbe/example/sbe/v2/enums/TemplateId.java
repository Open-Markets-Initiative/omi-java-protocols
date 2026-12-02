package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * templateId
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * OpraNbboQuoteMessage
     */
    OPRA_NBBO_QUOTE_MESSAGE(16),

    /**
     * OpraLastSaleMessage
     */
    OPRA_LAST_SALE_MESSAGE(17),

    /**
     * OpraOpenInterestMessage
     */
    OPRA_OPEN_INTEREST_MESSAGE(18),

    /**
     * OpraEndOfDaySummaryMessage
     */
    OPRA_END_OF_DAY_SUMMARY_MESSAGE(19),

    /**
     * OrderMessage
     */
    ORDER_MESSAGE(20),

    /**
     * MarketStateMessage
     */
    MARKET_STATE_MESSAGE(22),

    /**
     * InstrumentDefinitionMessage
     */
    INSTRUMENT_DEFINITION_MESSAGE(24),

    /**
     * OpraAdministrativeMessage
     */
    OPRA_ADMINISTRATIVE_MESSAGE(25),

    /**
     * OpraControlMessage
     */
    OPRA_CONTROL_MESSAGE(26),

    /**
     * OpraUnderlyingValueMessage
     */
    OPRA_UNDERLYING_VALUE_MESSAGE(27),

    /**
     * EquityTradeMessage
     */
    EQUITY_TRADE_MESSAGE(28),

    /**
     * EquityNbboQuoteMessage
     */
    EQUITY_NBBO_QUOTE_MESSAGE(29),

    /**
     * BookTopMessage
     */
    BOOK_TOP_MESSAGE(31),

    /**
     * SecurityGroupStatusMessage
     */
    SECURITY_GROUP_STATUS_MESSAGE(30),

    /**
     * BookOrderMessage
     */
    BOOK_ORDER_MESSAGE(32),

    /**
     * BookTradeMessage
     */
    BOOK_TRADE_MESSAGE(33),

    /**
     * IndexValueMessage
     */
    INDEX_VALUE_MESSAGE(34),

    /**
     * SymbolUniverseMessage
     */
    SYMBOL_UNIVERSE_MESSAGE(35),

    /**
     * TradingDayMessage
     */
    TRADING_DAY_MESSAGE(36);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
