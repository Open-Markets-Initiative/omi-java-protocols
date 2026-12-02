package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * MessageId
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageId {

    /**
     * OpraNbboQuote
     */
    OPRA_NBBO_QUOTE(16),

    /**
     * OpraLastSale
     */
    OPRA_LAST_SALE(17),

    /**
     * OpraOpenInterest
     */
    OPRA_OPEN_INTEREST(18),

    /**
     * OpraEndOfDaySummary
     */
    OPRA_END_OF_DAY_SUMMARY(19),

    /**
     * OrderMessage
     */
    ORDER_MESSAGE(20),

    /**
     * MarketStateMessage
     */
    MARKET_STATE_MESSAGE(21),

    /**
     * InstrumentDefinition
     */
    INSTRUMENT_DEFINITION(24),

    /**
     * OpraAdministrative
     */
    OPRA_ADMINISTRATIVE(25),

    /**
     * OpraControl
     */
    OPRA_CONTROL(26),

    /**
     * OpraUnderlyingValue
     */
    OPRA_UNDERLYING_VALUE(27),

    /**
     * Unset
     */
    UNSET(65535);

    private static final MessageId[] VALUES = values();

    private final int wire;

    MessageId(int wire) {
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
    public static MessageId get(int wire) {
        for (MessageId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
