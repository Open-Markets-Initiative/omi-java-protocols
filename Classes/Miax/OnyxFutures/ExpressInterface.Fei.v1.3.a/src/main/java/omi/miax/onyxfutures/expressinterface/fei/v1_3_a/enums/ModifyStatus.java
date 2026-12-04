package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifyStatus {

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
     * Cannot Find Order With Target Client Order Id
     */
    CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID('D', "Cannot Find Order With Target Client Order Id"),

    /**
     * Invalid Customer Order Handling Instruction
     */
    INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION('E', "Invalid Customer Order Handling Instruction"),

    /**
     * Invalid For Time In Force
     */
    INVALID_FOR_TIME_IN_FORCE('F', "Invalid For Time In Force"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Mpid Does Not Match Target Order
     */
    MPID_DOES_NOT_MATCH_TARGET_ORDER('J', "Mpid Does Not Match Target Order"),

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
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S', "Invalid Instrument Id"),

    /**
     * Invalid Target Client Order Id
     */
    INVALID_TARGET_CLIENT_ORDER_ID('T', "Invalid Target Client Order Id"),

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
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g', "Invalid Operator Id"),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h', "Invalid Operator Location"),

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
     * Invalid To Change Or Use Of Max Floor Qty
     */
    INVALID_TO_CHANGE_OR_USE_OF_MAX_FLOOR_QTY('w', "Invalid To Change Or Use Of Max Floor Qty"),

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

    ModifyStatus(char wire, String description) {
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
    public static Optional<ModifyStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(DUPLICATE_CLIENT_ORDER_ID);
            case 'B' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'D' -> Optional.of(CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID);
            case 'E' -> Optional.of(INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION);
            case 'F' -> Optional.of(INVALID_FOR_TIME_IN_FORCE);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'J' -> Optional.of(MPID_DOES_NOT_MATCH_TARGET_ORDER);
            case 'L' -> Optional.of(INVALID_SELF_TRADE_PROTECTION_GROUP);
            case 'M' -> Optional.of(INVALID_USE_SELF_TRADE_PROTECTION_GROUP);
            case 'N' -> Optional.of(INVALID_FOR_CURRENT_TRADING_STATUS);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'P' -> Optional.of(INVALID_PRICE);
            case 'Q' -> Optional.of(INVALID_SIZE);
            case 'S' -> Optional.of(INVALID_INSTRUMENT_ID);
            case 'T' -> Optional.of(INVALID_TARGET_CLIENT_ORDER_ID);
            case 'V' -> Optional.of(INVALID_PURGE_GROUP);
            case 'W' -> Optional.of(INVALID_ORDER_EXPIRY_DATE_OR_ITS_USE);
            case 'Y' -> Optional.of(BLOCKED_BY_USER_MASS_CANCEL);
            case 'a' -> Optional.of(BLOCKED_BY_MFP_HELP_DESK_MASS_CANCEL);
            case 'b' -> Optional.of(BLOCKED_BY_CRM);
            case 'g' -> Optional.of(INVALID_OPERATOR_ID);
            case 'h' -> Optional.of(INVALID_OPERATOR_LOCATION);
            case 'k' -> Optional.of(BLOCKED_BY_DROP_COPY_ACODACOSF_EVENT);
            case 'l' -> Optional.of(DAILY_TRADING_LIMIT_BREACH);
            case 'm' -> Optional.of(TRADING_COLLAR_PROTECTION);
            case 'p' -> Optional.of(RESTRICTION_FOR_CURRENT_TRADING_SESSION);
            case 'q' -> Optional.of(PRODUCT_RESTRICTION);
            case 'r' -> Optional.of(CUSTOMER_ORDER_FOR_REGULATED_ACCOUNT);
            case 's' -> Optional.of(FIRM_ORDER_FOR_SEGREGATED_ACCOUNT);
            case 'w' -> Optional.of(INVALID_TO_CHANGE_OR_USE_OF_MAX_FLOOR_QTY);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
