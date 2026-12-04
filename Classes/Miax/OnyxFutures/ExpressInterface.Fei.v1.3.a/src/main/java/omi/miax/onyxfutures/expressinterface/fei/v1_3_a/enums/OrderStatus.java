package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' ', "Successful"),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('A', "Duplicate Client Order Id"),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('B', "Not In Live Order Window"),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('C', "Invalid Order Type"),

    /**
     * Invalid Customer Order Handling Instruction
     */
    INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION('E', "Invalid Customer Order Handling Instruction"),

    /**
     * Invalid Time In Force Or Its Use
     */
    INVALID_TIME_IN_FORCE_OR_ITS_USE('F', "Invalid Time In Force Or Its Use"),

    /**
     * Invalid Self Trade Protection Level
     */
    INVALID_SELF_TRADE_PROTECTION_LEVEL('G', "Invalid Self Trade Protection Level"),

    /**
     * Invalid Self Trade Protection Instruction
     */
    INVALID_SELF_TRADE_PROTECTION_INSTRUCTION('H', "Invalid Self Trade Protection Instruction"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Invalid Use Self Trade Protection Instruction
     */
    INVALID_USE_SELF_TRADE_PROTECTION_INSTRUCTION('K', "Invalid Use Self Trade Protection Instruction"),

    /**
     * Invalid Self Trade Protection Group
     */
    INVALID_SELF_TRADE_PROTECTION_GROUP('L', "Invalid Self Trade Protection Group"),

    /**
     * Invalid Use Self Trade Protection Group
     */
    INVALID_USE_SELF_TRADE_PROTECTION_GROUP('M', "Invalid Use Self Trade Protection Group"),

    /**
     * Invalid For Current Trading Status
     */
    INVALID_FOR_CURRENT_TRADING_STATUS('N', "Invalid For Current Trading Status"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O', "Invalid Client Order Id"),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P', "Invalid Price"),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q', "Invalid Size"),

    /**
     * Invalid Use Minimum Qty
     */
    INVALID_USE_MINIMUM_QTY('R', "Invalid Use Minimum Qty"),

    /**
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S', "Invalid Instrument Id"),

    /**
     * Invalid Use Order Type
     */
    INVALID_USE_ORDER_TYPE('U', "Invalid Use Order Type"),

    /**
     * Invalid Purge Group
     */
    INVALID_PURGE_GROUP('V', "Invalid Purge Group"),

    /**
     * Invalid Order Expiry Date Or Its Use
     */
    INVALID_ORDER_EXPIRY_DATE_OR_ITS_USE('W', "Invalid Order Expiry Date Or Its Use"),

    /**
     * Blocked By User Mass Cancel
     */
    BLOCKED_BY_USER_MASS_CANCEL('Y', "Blocked By User Mass Cancel"),

    /**
     * Blocked By Mfp Help Desk Mass Cancel
     */
    BLOCKED_BY_MFP_HELP_DESK_MASS_CANCEL('a', "Blocked By Mfp Help Desk Mass Cancel"),

    /**
     * Blocked By Crm
     */
    BLOCKED_BY_CRM('b', "Blocked By Crm"),

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT('c', "Invalid Account"),

    /**
     * Invalid Trading Collar
     */
    INVALID_TRADING_COLLAR('d', "Invalid Trading Collar"),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g', "Invalid Operator Id"),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h', "Invalid Operator Location"),

    /**
     * Invalid Cti Code
     */
    INVALID_CTI_CODE('i', "Invalid Cti Code"),

    /**
     * Invalid Text Memo
     */
    INVALID_TEXT_MEMO('j', "Invalid Text Memo"),

    /**
     * Blocked By Drop Copy Acodacosf Event
     */
    BLOCKED_BY_DROP_COPY_ACODACOSF_EVENT('k', "Blocked By Drop Copy Acodacosf Event"),

    /**
     * Daily Trading Limit Breach
     */
    DAILY_TRADING_LIMIT_BREACH('l', "Daily Trading Limit Breach"),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('m', "Trading Collar Protection"),

    /**
     * Duplicate Order Protection
     */
    DUPLICATE_ORDER_PROTECTION('n', "Duplicate Order Protection"),

    /**
     * Order Type Restriction
     */
    ORDER_TYPE_RESTRICTION('o', "Order Type Restriction"),

    /**
     * Restriction For Current Trading Session
     */
    RESTRICTION_FOR_CURRENT_TRADING_SESSION('p', "Restriction For Current Trading Session"),

    /**
     * Product Restriction
     */
    PRODUCT_RESTRICTION('q', "Product Restriction"),

    /**
     * Customer Order For Regulated Account
     */
    CUSTOMER_ORDER_FOR_REGULATED_ACCOUNT('r', "Customer Order For Regulated Account"),

    /**
     * Firm Order For Segregated Account
     */
    FIRM_ORDER_FOR_SEGREGATED_ACCOUNT('s', "Firm Order For Segregated Account"),

    /**
     * Order Not Allowed When Eth Clearing Not Enabled
     */
    ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED('t', "Order Not Allowed When Eth Clearing Not Enabled"),

    /**
     * No Mbbo For Market Order With Protection Or Market Limit Order
     */
    NO_MBBO_FOR_MARKET_ORDER_WITH_PROTECTION_OR_MARKET_LIMIT_ORDER('u', "No Mbbo For Market Order With Protection Or Market Limit Order"),

    /**
     * Invalid Display Range Qty
     */
    INVALID_DISPLAY_RANGE_QTY('v', "Invalid Display Range Qty"),

    /**
     * Invalid Max Floor Qty
     */
    INVALID_MAX_FLOOR_QTY('w', "Invalid Max Floor Qty"),

    /**
     * Invalid Use Of Reserve Order Replenishment Timing Instruction
     */
    INVALID_USE_OF_RESERVE_ORDER_REPLENISHMENT_TIMING_INSTRUCTION('x', "Invalid Use Of Reserve Order Replenishment Timing Instruction"),

    /**
     * Invalid Order Type For Reserve Order
     */
    INVALID_ORDER_TYPE_FOR_RESERVE_ORDER('y', "Invalid Order Type For Reserve Order"),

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

    OrderStatus(char wire, String description) {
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
    public static Optional<OrderStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(DUPLICATE_CLIENT_ORDER_ID);
            case 'B' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'C' -> Optional.of(INVALID_ORDER_TYPE);
            case 'E' -> Optional.of(INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION);
            case 'F' -> Optional.of(INVALID_TIME_IN_FORCE_OR_ITS_USE);
            case 'G' -> Optional.of(INVALID_SELF_TRADE_PROTECTION_LEVEL);
            case 'H' -> Optional.of(INVALID_SELF_TRADE_PROTECTION_INSTRUCTION);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'K' -> Optional.of(INVALID_USE_SELF_TRADE_PROTECTION_INSTRUCTION);
            case 'L' -> Optional.of(INVALID_SELF_TRADE_PROTECTION_GROUP);
            case 'M' -> Optional.of(INVALID_USE_SELF_TRADE_PROTECTION_GROUP);
            case 'N' -> Optional.of(INVALID_FOR_CURRENT_TRADING_STATUS);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'P' -> Optional.of(INVALID_PRICE);
            case 'Q' -> Optional.of(INVALID_SIZE);
            case 'R' -> Optional.of(INVALID_USE_MINIMUM_QTY);
            case 'S' -> Optional.of(INVALID_INSTRUMENT_ID);
            case 'U' -> Optional.of(INVALID_USE_ORDER_TYPE);
            case 'V' -> Optional.of(INVALID_PURGE_GROUP);
            case 'W' -> Optional.of(INVALID_ORDER_EXPIRY_DATE_OR_ITS_USE);
            case 'Y' -> Optional.of(BLOCKED_BY_USER_MASS_CANCEL);
            case 'a' -> Optional.of(BLOCKED_BY_MFP_HELP_DESK_MASS_CANCEL);
            case 'b' -> Optional.of(BLOCKED_BY_CRM);
            case 'c' -> Optional.of(INVALID_ACCOUNT);
            case 'd' -> Optional.of(INVALID_TRADING_COLLAR);
            case 'g' -> Optional.of(INVALID_OPERATOR_ID);
            case 'h' -> Optional.of(INVALID_OPERATOR_LOCATION);
            case 'i' -> Optional.of(INVALID_CTI_CODE);
            case 'j' -> Optional.of(INVALID_TEXT_MEMO);
            case 'k' -> Optional.of(BLOCKED_BY_DROP_COPY_ACODACOSF_EVENT);
            case 'l' -> Optional.of(DAILY_TRADING_LIMIT_BREACH);
            case 'm' -> Optional.of(TRADING_COLLAR_PROTECTION);
            case 'n' -> Optional.of(DUPLICATE_ORDER_PROTECTION);
            case 'o' -> Optional.of(ORDER_TYPE_RESTRICTION);
            case 'p' -> Optional.of(RESTRICTION_FOR_CURRENT_TRADING_SESSION);
            case 'q' -> Optional.of(PRODUCT_RESTRICTION);
            case 'r' -> Optional.of(CUSTOMER_ORDER_FOR_REGULATED_ACCOUNT);
            case 's' -> Optional.of(FIRM_ORDER_FOR_SEGREGATED_ACCOUNT);
            case 't' -> Optional.of(ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED);
            case 'u' -> Optional.of(NO_MBBO_FOR_MARKET_ORDER_WITH_PROTECTION_OR_MARKET_LIMIT_ORDER);
            case 'v' -> Optional.of(INVALID_DISPLAY_RANGE_QTY);
            case 'w' -> Optional.of(INVALID_MAX_FLOOR_QTY);
            case 'x' -> Optional.of(INVALID_USE_OF_RESERVE_ORDER_REPLENISHMENT_TIMING_INSTRUCTION);
            case 'y' -> Optional.of(INVALID_ORDER_TYPE_FOR_RESERVE_ORDER);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
