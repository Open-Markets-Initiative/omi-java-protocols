package omi.miax.pearloptions.expressorders.meo.v2_2_b.enums;

import java.util.Optional;

/**
 * Order status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderStatus {

    /**
     * Successfully Accepted
     */
    SUCCESSFULLY_ACCEPTED(' ', "Successfully Accepted"),

    /**
     * Market Order Not Accepted During Luld
     */
    MARKET_ORDER_NOT_ACCEPTED_DURING_LULD('A', "Market Order Not Accepted During Luld"),

    /**
     * Too Wide For Sell Market Zero Bid
     */
    TOO_WIDE_FOR_SELL_MARKET_ZERO_BID('B', "Too Wide For Sell Market Zero Bid"),

    /**
     * Request cannot be completed
     */
    PEARL_CLOSED_FOR_TRADING_OF_THIS_PRODUCT('C', "Request cannot be completed"),

    /**
     * Market Too Wide To Accept Market Order
     */
    MARKET_TOO_WIDE_TO_ACCEPT_MARKET_ORDER('E', "Market Too Wide To Accept Market Order"),

    /**
     * Buy Sell Limit Too Aggressive
     */
    BUY_SELL_LIMIT_TOO_AGGRESSIVE('F', "Buy Sell Limit Too Aggressive"),

    /**
     * Max Open Orders Exceeded
     */
    MAX_OPEN_ORDERS_EXCEEDED('G', "Max Open Orders Exceeded"),

    /**
     * Max Open Contracts Exceeded
     */
    MAX_OPEN_CONTRACTS_EXCEEDED('H', "Max Open Contracts Exceeded"),

    /**
     * Invalid Tif When Option Not Trading
     */
    INVALID_TIF_WHEN_OPTION_NOT_TRADING('I', "Invalid Tif When Option Not Trading"),

    /**
     * Invalid Order Instruction When Option Not Trading
     */
    INVALID_ORDER_INSTRUCTION_WHEN_OPTION_NOT_TRADING('J', "Invalid Order Instruction When Option Not Trading"),

    /**
     * No A R Order To Cancel
     */
    NO_AR_ORDER_TO_CANCEL('K', "No A R Order To Cancel"),

    /**
     * Order Received While Not In Low
     */
    ORDER_RECEIVED_WHILE_NOT_IN_LOW('L', "Order Received While Not In Low"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('N', "Invalid Client Order Id"),

    /**
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('O', "Invalid Product Id"),

    /**
     * Invalid Or Protected Price
     */
    INVALID_OR_PROTECTED_PRICE('P', "Invalid Or Protected Price"),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q', "Invalid Size"),

    /**
     * Rejected Due To Order Protection
     */
    REJECTED_DUE_TO_ORDER_PROTECTION('R', "Rejected Due To Order Protection"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S', "Invalid Side"),

    /**
     * Invalid Target Client Order Id
     */
    INVALID_TARGET_CLIENT_ORDER_ID('T', "Invalid Target Client Order Id"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U', "Unknown Mpid"),

    /**
     * Invalid To Change
     */
    INVALID_TO_CHANGE('V', "Invalid To Change"),

    /**
     * When product mismatches
     */
    INVALID_CANCEL_REQUEST('W', "When product mismatches"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Invalid For Mpid
     */
    INVALID_FOR_MPID('Y', "Invalid For Mpid"),

    /**
     * Invalid Origin
     */
    INVALID_ORIGIN('1', "Invalid Origin"),

    /**
     * Invalid Tif
     */
    INVALID_TIF('2', "Invalid Tif"),

    /**
     * Opening position not allowed
     */
    RESTRICTED_OPTION('3', "Opening position not allowed"),

    /**
     * Non Tradable Option
     */
    NON_TRADABLE_OPTION('4', "Non Tradable Option"),

    /**
     * Incompatible Order Type
     */
    INCOMPATIBLE_ORDER_TYPE('5', "Incompatible Order Type"),

    /**
     * Incompatible Tif
     */
    INCOMPATIBLE_TIF('6', "Incompatible Tif"),

    /**
     * Invalid Order Instruction
     */
    INVALID_ORDER_INSTRUCTION('7', "Invalid Order Instruction"),

    /**
     * Invalid Open Close
     */
    INVALID_OPEN_CLOSE('8', "Invalid Open Close"),

    /**
     * Invalid Covered Un Covered
     */
    INVALID_COVERED_UN_COVERED('9', "Invalid Covered Un Covered"),

    /**
     * Invalid Mvp Ticks
     */
    INVALID_MVP_TICKS('0', "Invalid Mvp Ticks"),

    /**
     * Invalid Clearing Account
     */
    INVALID_CLEARING_ACCOUNT('a', "Invalid Clearing Account"),

    /**
     * Blocked By Occ Kill Switch
     */
    BLOCKED_BY_OCC_KILL_SWITCH('b', "Blocked By Occ Kill Switch"),

    /**
     * Blocked By Rpm
     */
    BLOCKED_BY_RPM('c', "Blocked By Rpm"),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('e', "Duplicate Client Order Id"),

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT('f', "Invalid Account"),

    /**
     * Invalid Liquidity Unit Type
     */
    INVALID_LIQUIDITY_UNIT_TYPE('g', "Invalid Liquidity Unit Type"),

    /**
     * Invalid Cmta Specified
     */
    INVALID_CMTA_SPECIFIED('h', "Invalid Cmta Specified"),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('s', "Rejected Due To Single Side Liquidity Protection In Effect"),

    /**
     * Invalid Additional Text
     */
    INVALID_ADDITIONAL_TEXT('t', "Invalid Additional Text"),

    /**
     * Rejected Due To Slap Protection In Effect
     */
    REJECTED_DUE_TO_SLAP_PROTECTION_IN_EFFECT('u', "Rejected Due To Slap Protection In Effect"),

    /**
     * Slap Code Specified For An Immediate Order
     */
    SLAP_CODE_SPECIFIED_FOR_AN_IMMEDIATE_ORDER('v', "Slap Code Specified For An Immediate Order"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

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
            case ' ' -> Optional.of(SUCCESSFULLY_ACCEPTED);
            case 'A' -> Optional.of(MARKET_ORDER_NOT_ACCEPTED_DURING_LULD);
            case 'B' -> Optional.of(TOO_WIDE_FOR_SELL_MARKET_ZERO_BID);
            case 'C' -> Optional.of(PEARL_CLOSED_FOR_TRADING_OF_THIS_PRODUCT);
            case 'E' -> Optional.of(MARKET_TOO_WIDE_TO_ACCEPT_MARKET_ORDER);
            case 'F' -> Optional.of(BUY_SELL_LIMIT_TOO_AGGRESSIVE);
            case 'G' -> Optional.of(MAX_OPEN_ORDERS_EXCEEDED);
            case 'H' -> Optional.of(MAX_OPEN_CONTRACTS_EXCEEDED);
            case 'I' -> Optional.of(INVALID_TIF_WHEN_OPTION_NOT_TRADING);
            case 'J' -> Optional.of(INVALID_ORDER_INSTRUCTION_WHEN_OPTION_NOT_TRADING);
            case 'K' -> Optional.of(NO_AR_ORDER_TO_CANCEL);
            case 'L' -> Optional.of(ORDER_RECEIVED_WHILE_NOT_IN_LOW);
            case 'N' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'O' -> Optional.of(INVALID_PRODUCT_ID);
            case 'P' -> Optional.of(INVALID_OR_PROTECTED_PRICE);
            case 'Q' -> Optional.of(INVALID_SIZE);
            case 'R' -> Optional.of(REJECTED_DUE_TO_ORDER_PROTECTION);
            case 'S' -> Optional.of(INVALID_SIDE);
            case 'T' -> Optional.of(INVALID_TARGET_CLIENT_ORDER_ID);
            case 'U' -> Optional.of(UNKNOWN_MPID);
            case 'V' -> Optional.of(INVALID_TO_CHANGE);
            case 'W' -> Optional.of(INVALID_CANCEL_REQUEST);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'Y' -> Optional.of(INVALID_FOR_MPID);
            case '1' -> Optional.of(INVALID_ORIGIN);
            case '2' -> Optional.of(INVALID_TIF);
            case '3' -> Optional.of(RESTRICTED_OPTION);
            case '4' -> Optional.of(NON_TRADABLE_OPTION);
            case '5' -> Optional.of(INCOMPATIBLE_ORDER_TYPE);
            case '6' -> Optional.of(INCOMPATIBLE_TIF);
            case '7' -> Optional.of(INVALID_ORDER_INSTRUCTION);
            case '8' -> Optional.of(INVALID_OPEN_CLOSE);
            case '9' -> Optional.of(INVALID_COVERED_UN_COVERED);
            case '0' -> Optional.of(INVALID_MVP_TICKS);
            case 'a' -> Optional.of(INVALID_CLEARING_ACCOUNT);
            case 'b' -> Optional.of(BLOCKED_BY_OCC_KILL_SWITCH);
            case 'c' -> Optional.of(BLOCKED_BY_RPM);
            case 'e' -> Optional.of(DUPLICATE_CLIENT_ORDER_ID);
            case 'f' -> Optional.of(INVALID_ACCOUNT);
            case 'g' -> Optional.of(INVALID_LIQUIDITY_UNIT_TYPE);
            case 'h' -> Optional.of(INVALID_CMTA_SPECIFIED);
            case 's' -> Optional.of(REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT);
            case 't' -> Optional.of(INVALID_ADDITIONAL_TEXT);
            case 'u' -> Optional.of(REJECTED_DUE_TO_SLAP_PROTECTION_IN_EFFECT);
            case 'v' -> Optional.of(SLAP_CODE_SPECIFIED_FOR_AN_IMMEDIATE_ORDER);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
