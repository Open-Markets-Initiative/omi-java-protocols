package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Cancelled Due To Cumulative Risk Metrics
     */
    CANCELLED_DUE_TO_CUMULATIVE_RISK_METRICS('A'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('B'),

    /**
     * Time In Force Cancelled
     */
    TIME_IN_FORCE_CANCELLED('C'),

    /**
     * Auto Cancel On Disconnect Acod
     */
    AUTO_CANCEL_ON_DISCONNECT_ACOD('D'),

    /**
     * Post Only Order Is Lockingcrossing Miax Pearl Equities Bbo
     */
    POST_ONLY_ORDER_IS_LOCKINGCROSSING_MIAX_PEARL_EQUITIES_BBO('E'),

    /**
     * Auto Cancel On System Failure Acosf
     */
    AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF('F'),

    /**
     * Cancelled Due To Price Sliding Instruction
     */
    CANCELLED_DUE_TO_PRICE_SLIDING_INSTRUCTION('G'),

    /**
     * Cancelled By Helpdesk Or Over Miax Member Firm Portal Api
     */
    CANCELLED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL_API('H'),

    /**
     * Order Expired
     */
    ORDER_EXPIRED('I'),

    /**
     * Symbol Trading Status Makes Pac Market Order Non Tradeable
     */
    SYMBOL_TRADING_STATUS_MAKES_PAC_MARKET_ORDER_NON_TRADEABLE('J'),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('K'),

    /**
     * Sell Short Iso When Short Sale Price Test Is In Effect
     */
    SELL_SHORT_ISO_WHEN_SHORT_SALE_PRICE_TEST_IS_IN_EFFECT('L'),

    /**
     * Symbol Is Not Trading
     */
    SYMBOL_IS_NOT_TRADING('M'),

    /**
     * Limit Order Price Protection
     */
    LIMIT_ORDER_PRICE_PROTECTION('N'),

    /**
     * Route To Primary Listing Market Rejected
     */
    ROUTE_TO_PRIMARY_LISTING_MARKET_REJECTED('O'),

    /**
     * Cancelled By A Mass Cancel Request Over A Priority Purge Port
     */
    CANCELLED_BY_A_MASS_CANCEL_REQUEST_OVER_A_PRIORITY_PURGE_PORT('P'),

    /**
     * Unexpected Cancel By Primary Listing Market
     */
    UNEXPECTED_CANCEL_BY_PRIMARY_LISTING_MARKET('Q'),

    /**
     * Cancelled Due To Failed Price Improvement Route
     */
    CANCELLED_DUE_TO_FAILED_PRICE_IMPROVEMENT_ROUTE('R'),

    /**
     * Cancelled Due To Primary Auction Route Timeout
     */
    CANCELLED_DUE_TO_PRIMARY_AUCTION_ROUTE_TIMEOUT('S'),

    /**
     * Cancelled Due To Order Rate Protection
     */
    CANCELLED_DUE_TO_ORDER_RATE_PROTECTION('T'),

    /**
     * Cancelled By User Through Order Entry Session
     */
    CANCELLED_BY_USER_THROUGH_ORDER_ENTRY_SESSION('U'),

    /**
     * Invalid Pegged Order Price
     */
    INVALID_PEGGED_ORDER_PRICE('V'),

    /**
     * Pac Order Cancelled As Security Is Halted And Closing Auction At Primary Listing Market Will Not Be Conducted
     */
    PAC_ORDER_CANCELLED_AS_SECURITY_IS_HALTED_AND_CLOSING_AUCTION_AT_PRIMARY_LISTING_MARKET_WILL_NOT_BE_CONDUCTED('W'),

    /**
     * Not Applicable Used When Pending Cancel Status Is X
     */
    NOT_APPLICABLE_USED_WHEN_PENDING_CANCEL_STATUS_IS_X('X'),

    /**
     * Primary Auction Order Is Cancelled Due To A Modification Reject From Primary Listing Market
     */
    PRIMARY_AUCTION_ORDER_IS_CANCELLED_DUE_TO_A_MODIFICATION_REJECT_FROM_PRIMARY_LISTING_MARKET('Y'),

    /**
     * Cancelled Due To Market Impact Collar
     */
    CANCELLED_DUE_TO_MARKET_IMPACT_COLLAR('0'),

    /**
     * Full cancel due to Self Trade Protection
     */
    CANCEL_NEWEST_INSTRUCTION('1'),

    /**
     * Full cancel due to Self Trade Protection
     */
    CANCEL_OLDEST_INSTRUCTION('2'),

    /**
     * Full cancel due to Self Trade Protection
     */
    CANCEL_BOTH_INSTRUCTION('3'),

    /**
     * Full/Partial cancel due to Self-Trade Protection
     */
    DECREMENT_AND_CANCEL_INSTRUCTION('4'),

    /**
     * Cancelled Due To Drop Copy Acod Event
     */
    CANCELLED_DUE_TO_DROP_COPY_ACOD_EVENT('5'),

    /**
     * Cancelled Due To Drop Copy Acosf Event
     */
    CANCELLED_DUE_TO_DROP_COPY_ACOSF_EVENT('6'),

    /**
     * Cancelled As Order Did Not Set Nbbo
     */
    CANCELLED_AS_ORDER_DID_NOT_SET_NBBO('7'),

    /**
     * Cancelled By User Through A Session Other Than The Order Entry Session
     */
    CANCELLED_BY_USER_THROUGH_A_SESSION_OTHER_THAN_THE_ORDER_ENTRY_SESSION('8'),

    /**
     * Cancelled By Aggressive Side Purge Asp Request
     */
    CANCELLED_BY_AGGRESSIVE_SIDE_PURGE_ASP_REQUEST('9'),

    /**
     * Early Trading Session Restriction
     */
    EARLY_TRADING_SESSION_RESTRICTION('@'),

    /**
     * Late Trading Session Restriction
     */
    LATE_TRADING_SESSION_RESTRICTION('#'),

    /**
     * Cancelled As Order Did Not Set Nbbo With Size
     */
    CANCELLED_AS_ORDER_DID_NOT_SET_NBBO_WITH_SIZE('$'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
