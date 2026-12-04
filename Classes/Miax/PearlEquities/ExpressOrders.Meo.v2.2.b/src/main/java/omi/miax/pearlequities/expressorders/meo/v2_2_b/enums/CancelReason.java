package omi.miax.pearlequities.expressorders.meo.v2_2_b.enums;

import java.util.Optional;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Canceled Due To Cumulative Risk Metrics
     */
    CANCELED_DUE_TO_CUMULATIVE_RISK_METRICS('A', "Canceled Due To Cumulative Risk Metrics"),

    /**
     * Full Partial Cancel Due To Self Trade Protection
     */
    FULL_PARTIAL_CANCEL_DUE_TO_SELF_TRADE_PROTECTION('B', "Full Partial Cancel Due To Self Trade Protection"),

    /**
     * Time In Force Canceled
     */
    TIME_IN_FORCE_CANCELED('C', "Time In Force Canceled"),

    /**
     * Auto Cancel On Disconnect Acod
     */
    AUTO_CANCEL_ON_DISCONNECT_ACOD('D', "Auto Cancel On Disconnect Acod"),

    /**
     * Post Only Order Is Lockingcrossing Miax Pearl Equities Bbo
     */
    POST_ONLY_ORDER_IS_LOCKINGCROSSING_MIAX_PEARL_EQUITIES_BBO('E', "Post Only Order Is Lockingcrossing Miax Pearl Equities Bbo"),

    /**
     * Auto Cancel On System Failure Acosf
     */
    AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF('F', "Auto Cancel On System Failure Acosf"),

    /**
     * Canceled Due To Price Sliding Instruction
     */
    CANCELED_DUE_TO_PRICE_SLIDING_INSTRUCTION('G', "Canceled Due To Price Sliding Instruction"),

    /**
     * Canceled By Helpdesk Or Over Miax Member Firm Portal
     */
    CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('H', "Canceled By Helpdesk Or Over Miax Member Firm Portal"),

    /**
     * Order Expired
     */
    ORDER_EXPIRED('I', "Order Expired"),

    /**
     * Symbol Trading Status Makes Pac Market Order Non Tradeable
     */
    SYMBOL_TRADING_STATUS_MAKES_PAC_MARKET_ORDER_NON_TRADEABLE('J', "Symbol Trading Status Makes Pac Market Order Non Tradeable"),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('K', "Trading Collar Protection"),

    /**
     * Sell Short Iso When Short Sale Price Test Is In Effect
     */
    SELL_SHORT_ISO_WHEN_SHORT_SALE_PRICE_TEST_IS_IN_EFFECT('L', "Sell Short Iso When Short Sale Price Test Is In Effect"),

    /**
     * Symbol Is Not Trading
     */
    SYMBOL_IS_NOT_TRADING('M', "Symbol Is Not Trading"),

    /**
     * Limit Order Price Protection
     */
    LIMIT_ORDER_PRICE_PROTECTION('N', "Limit Order Price Protection"),

    /**
     * Route To Primary Listing Market Rejected
     */
    ROUTE_TO_PRIMARY_LISTING_MARKET_REJECTED('O', "Route To Primary Listing Market Rejected"),

    /**
     * Canceled By A Mass Cancel Request Over A Priority Purge Port
     */
    CANCELED_BY_A_MASS_CANCEL_REQUEST_OVER_A_PRIORITY_PURGE_PORT('P', "Canceled By A Mass Cancel Request Over A Priority Purge Port"),

    /**
     * Unexpected Cancel By Primary Listing Market
     */
    UNEXPECTED_CANCEL_BY_PRIMARY_LISTING_MARKET('Q', "Unexpected Cancel By Primary Listing Market"),

    /**
     * Canceled Due To Failed Price Improvement Route
     */
    CANCELED_DUE_TO_FAILED_PRICE_IMPROVEMENT_ROUTE('R', "Canceled Due To Failed Price Improvement Route"),

    /**
     * Canceled Due To Primary Auction Route Timeout
     */
    CANCELED_DUE_TO_PRIMARY_AUCTION_ROUTE_TIMEOUT('S', "Canceled Due To Primary Auction Route Timeout"),

    /**
     * Canceled Due To Order Rate Metric Protection
     */
    CANCELED_DUE_TO_ORDER_RATE_METRIC_PROTECTION('T', "Canceled Due To Order Rate Metric Protection"),

    /**
     * Canceled By User
     */
    CANCELED_BY_USER('U', "Canceled By User"),

    /**
     * Invalid Pegged Order Price
     */
    INVALID_PEGGED_ORDER_PRICE('V', "Invalid Pegged Order Price"),

    /**
     * Not Applicable Used When Pending Cancel Status Is X
     */
    NOT_APPLICABLE_USED_WHEN_PENDING_CANCEL_STATUS_IS_X('X', "Not Applicable Used When Pending Cancel Status Is X"),

    /**
     * Canceled Due To Market Impact Collar
     */
    CANCELED_DUE_TO_MARKET_IMPACT_COLLAR('0', "Canceled Due To Market Impact Collar"),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z', "Undefined Reason"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    CancelReason(char wire, String description) {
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
    public static Optional<CancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(CANCELED_DUE_TO_CUMULATIVE_RISK_METRICS);
            case 'B' -> Optional.of(FULL_PARTIAL_CANCEL_DUE_TO_SELF_TRADE_PROTECTION);
            case 'C' -> Optional.of(TIME_IN_FORCE_CANCELED);
            case 'D' -> Optional.of(AUTO_CANCEL_ON_DISCONNECT_ACOD);
            case 'E' -> Optional.of(POST_ONLY_ORDER_IS_LOCKINGCROSSING_MIAX_PEARL_EQUITIES_BBO);
            case 'F' -> Optional.of(AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF);
            case 'G' -> Optional.of(CANCELED_DUE_TO_PRICE_SLIDING_INSTRUCTION);
            case 'H' -> Optional.of(CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL);
            case 'I' -> Optional.of(ORDER_EXPIRED);
            case 'J' -> Optional.of(SYMBOL_TRADING_STATUS_MAKES_PAC_MARKET_ORDER_NON_TRADEABLE);
            case 'K' -> Optional.of(TRADING_COLLAR_PROTECTION);
            case 'L' -> Optional.of(SELL_SHORT_ISO_WHEN_SHORT_SALE_PRICE_TEST_IS_IN_EFFECT);
            case 'M' -> Optional.of(SYMBOL_IS_NOT_TRADING);
            case 'N' -> Optional.of(LIMIT_ORDER_PRICE_PROTECTION);
            case 'O' -> Optional.of(ROUTE_TO_PRIMARY_LISTING_MARKET_REJECTED);
            case 'P' -> Optional.of(CANCELED_BY_A_MASS_CANCEL_REQUEST_OVER_A_PRIORITY_PURGE_PORT);
            case 'Q' -> Optional.of(UNEXPECTED_CANCEL_BY_PRIMARY_LISTING_MARKET);
            case 'R' -> Optional.of(CANCELED_DUE_TO_FAILED_PRICE_IMPROVEMENT_ROUTE);
            case 'S' -> Optional.of(CANCELED_DUE_TO_PRIMARY_AUCTION_ROUTE_TIMEOUT);
            case 'T' -> Optional.of(CANCELED_DUE_TO_ORDER_RATE_METRIC_PROTECTION);
            case 'U' -> Optional.of(CANCELED_BY_USER);
            case 'V' -> Optional.of(INVALID_PEGGED_ORDER_PRICE);
            case 'X' -> Optional.of(NOT_APPLICABLE_USED_WHEN_PENDING_CANCEL_STATUS_IS_X);
            case '0' -> Optional.of(CANCELED_DUE_TO_MARKET_IMPACT_COLLAR);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
