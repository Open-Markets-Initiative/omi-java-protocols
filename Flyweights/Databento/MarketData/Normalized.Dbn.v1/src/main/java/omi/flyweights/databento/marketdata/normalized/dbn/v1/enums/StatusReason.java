package omi.flyweights.databento.marketdata.normalized.dbn.v1.enums;

/**
 * Additional details about the cause of the status change
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StatusReason {

    /**
     * None
     */
    NONE(0),

    /**
     * Scheduled
     */
    SCHEDULED(1),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION(2),

    /**
     * Market Event
     */
    MARKET_EVENT(3),

    /**
     * Instrument Activation
     */
    INSTRUMENT_ACTIVATION(4),

    /**
     * Instrument Expiration
     */
    INSTRUMENT_EXPIRATION(5),

    /**
     * Recovery In Process
     */
    RECOVERY_IN_PROCESS(6),

    /**
     * Regulatory
     */
    REGULATORY(10),

    /**
     * Administrative
     */
    ADMINISTRATIVE(11),

    /**
     * Non Compliance
     */
    NON_COMPLIANCE(12),

    /**
     * Filings Not Current
     */
    FILINGS_NOT_CURRENT(13),

    /**
     * Sec Trading Suspension
     */
    SEC_TRADING_SUSPENSION(14),

    /**
     * New Issue
     */
    NEW_ISSUE(15),

    /**
     * Issue Available
     */
    ISSUE_AVAILABLE(16),

    /**
     * Issues Reviewed
     */
    ISSUES_REVIEWED(17),

    /**
     * Filing Reqs Satisfied
     */
    FILING_REQS_SATISFIED(18),

    /**
     * News Pending
     */
    NEWS_PENDING(30),

    /**
     * News Released
     */
    NEWS_RELEASED(31),

    /**
     * News And Resumption Times
     */
    NEWS_AND_RESUMPTION_TIMES(32),

    /**
     * News Not Forthcoming
     */
    NEWS_NOT_FORTHCOMING(33),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE(40),

    /**
     * Luld Pause
     */
    LULD_PAUSE(50),

    /**
     * Operational
     */
    OPERATIONAL(60),

    /**
     * Additional Information Requested
     */
    ADDITIONAL_INFORMATION_REQUESTED(70),

    /**
     * Merger Effective
     */
    MERGER_EFFECTIVE(80),

    /**
     * Etf
     */
    ETF(90),

    /**
     * Corporate Action
     */
    CORPORATE_ACTION(100),

    /**
     * New Security Offering
     */
    NEW_SECURITY_OFFERING(110),

    /**
     * Market Wide Halt Level1
     */
    MARKET_WIDE_HALT_LEVEL_1(120),

    /**
     * Market Wide Halt Level2
     */
    MARKET_WIDE_HALT_LEVEL_2(121),

    /**
     * Market Wide Halt Level3
     */
    MARKET_WIDE_HALT_LEVEL_3(122),

    /**
     * Market Wide Halt Carryover
     */
    MARKET_WIDE_HALT_CARRYOVER(123),

    /**
     * Market Wide Halt Resumption
     */
    MARKET_WIDE_HALT_RESUMPTION(124),

    /**
     * Quotation Not Available
     */
    QUOTATION_NOT_AVAILABLE(130);

    private static final StatusReason[] VALUES = values();

    private final int wire;

    StatusReason(int wire) {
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
    public static StatusReason get(int wire) {
        for (StatusReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
