package omi.flyweights.miax.pearlequities.expressorders.meo.v2_5.enums;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Canceled Due To Cumulative Risk Metrics
     */
    CANCELED_DUE_TO_CUMULATIVE_RISK_METRICS('A'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('B'),

    /**
     * Time In Force Canceled
     */
    TIME_IN_FORCE_CANCELED('C'),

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
     * Canceled Due To Price Sliding Instruction
     */
    CANCELED_DUE_TO_PRICE_SLIDING_INSTRUCTION('G'),

    /**
     * Canceled By Helpdesk Or Over Miax Member Firm Portal
     */
    CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('H'),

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
     * Canceled By A Mass Cancel Request Over A Priority Purge Port
     */
    CANCELED_BY_A_MASS_CANCEL_REQUEST_OVER_A_PRIORITY_PURGE_PORT('P'),

    /**
     * Unexpected Cancel By Primary Listing Market
     */
    UNEXPECTED_CANCEL_BY_PRIMARY_LISTING_MARKET('Q'),

    /**
     * Canceled Due To Failed Price Improvement Route
     */
    CANCELED_DUE_TO_FAILED_PRICE_IMPROVEMENT_ROUTE('R'),

    /**
     * Canceled Due To Primary Auction Route Timeout
     */
    CANCELED_DUE_TO_PRIMARY_AUCTION_ROUTE_TIMEOUT('S'),

    /**
     * Canceled Due To Order Rate Protection
     */
    CANCELED_DUE_TO_ORDER_RATE_PROTECTION('T'),

    /**
     * Canceled By User
     */
    CANCELED_BY_USER('U'),

    /**
     * Invalid Pegged Order Price
     */
    INVALID_PEGGED_ORDER_PRICE('V'),

    /**
     * Pac Order Canceled As Security Is Halted And Closing Auction At Primary Listing Market Will Not Be Conducted
     */
    PAC_ORDER_CANCELED_AS_SECURITY_IS_HALTED_AND_CLOSING_AUCTION_AT_PRIMARY_LISTING_MARKET_WILL_NOT_BE_CONDUCTED('W'),

    /**
     * Not Applicable Used When Pending Cancel Status Is X
     */
    NOT_APPLICABLE_USED_WHEN_PENDING_CANCEL_STATUS_IS_X('X'),

    /**
     * Primary Auction Order Is Canceled Due To A Modification Reject From Primary Listing Market
     */
    PRIMARY_AUCTION_ORDER_IS_CANCELED_DUE_TO_A_MODIFICATION_REJECT_FROM_PRIMARY_LISTING_MARKET('Y'),

    /**
     * Canceled Due To Market Impact Collar
     */
    CANCELED_DUE_TO_MARKET_IMPACT_COLLAR('0'),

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
     * Canceled Due To Drop Copy Acod Event
     */
    CANCELED_DUE_TO_DROP_COPY_ACOD_EVENT('5'),

    /**
     * Canceled Due To Drop Copy Acosf Event
     */
    CANCELED_DUE_TO_DROP_COPY_ACOSF_EVENT('6'),

    /**
     * Canceled As Order Did Not Set Nbbo
     */
    CANCELED_AS_ORDER_DID_NOT_SET_NBBO('7'),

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
