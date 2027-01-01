package omi.miax.sapphireoptions.expressorders.meo.v1_1_e.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Request accepted successfully; Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful
     */
    SUCCESSFUL(' ', "Request accepted successfully; Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful"),

    /**
     * Liquidity Protection Reset Response; Invalid Security ID scope in the Single Side Liquidity Protection Reset Response
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT('A', "Liquidity Protection Reset Response; Invalid Security ID scope in the Single Side Liquidity Protection Reset Response"),

    /**
     * Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Security ID in the Single Side Liquidity Protection Reset Response; Sapphire closed for trading of this strategy (request cannot be completed) in the Complex Binary Order Response
     */
    CANNOT_CANCEL_WHILE_NOT_IN_LOW('C', "Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Security ID in the Single Side Liquidity Protection Reset Response; Sapphire closed for trading of this strategy (request cannot be completed) in the Complex Binary Order Response"),

    /**
     * Single Side Liquidity Protection Reset Response
     */
    SINGLE_SIDE_PROTECTION_IS_NOT_ENABLED_FOR_THE_SPECIFIED_MPID('E', "Single Side Liquidity Protection Reset Response"),

    /**
     * Liquidity Protection Reset Response
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F', "Liquidity Protection Reset Response"),

    /**
     * Complex Binary Order Response
     */
    COMPLEX_FEATURE_DISABLED('G', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    INVALID_STRATEGY_ID('I', "Complex Binary Order Response"),

    /**
     * Liquidity Mass Cancel Response; Outside Price Range for Strategy in the Complex Binary Order Response
     */
    MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE('J', "Liquidity Mass Cancel Response; Outside Price Range for Strategy in the Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    NOT_IN_LOW('K', "Complex Binary Order Response"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Liquidity Mass Cancel Response
     */
    ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED('N', "Liquidity Mass Cancel Response"),

    /**
     * Complex Binary Order Response
     */
    INVALID_PRICE('P', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_ORDER_PROTECTION('R', "Complex Binary Order Response"),

    /**
     * Single Side Liquidity Protection Reset Response and Complex Binary Order Response
     */
    INVALID_SIDE('S', "Single Side Liquidity Protection Reset Response and Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    INVALID_TIME_IN_FORCE('T', "Complex Binary Order Response"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Complex Binary Order Response
     */
    INVALID_SIZE('V', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    REQUEST_IS_NOT_PERMITTED('X', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    BLOCKED_BY_OCC_KILL_SWITCH('b', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED('7', "Complex Binary Order Response"),

    /**
     * Complex Binary Order Response
     */
    INVALID_SELL_SHORT_INDICATOR('8', "Complex Binary Order Response"),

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

    Status(char wire, String description) {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'C' -> Optional.of(CANNOT_CANCEL_WHILE_NOT_IN_LOW);
            case 'E' -> Optional.of(SINGLE_SIDE_PROTECTION_IS_NOT_ENABLED_FOR_THE_SPECIFIED_MPID);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'G' -> Optional.of(COMPLEX_FEATURE_DISABLED);
            case 'I' -> Optional.of(INVALID_STRATEGY_ID);
            case 'J' -> Optional.of(MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE);
            case 'K' -> Optional.of(NOT_IN_LOW);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'N' -> Optional.of(ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED);
            case 'P' -> Optional.of(INVALID_PRICE);
            case 'R' -> Optional.of(REJECTED_DUE_TO_ORDER_PROTECTION);
            case 'S' -> Optional.of(INVALID_SIDE);
            case 'T' -> Optional.of(INVALID_TIME_IN_FORCE);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'V' -> Optional.of(INVALID_SIZE);
            case 'X' -> Optional.of(REQUEST_IS_NOT_PERMITTED);
            case 'Y' -> Optional.of(REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT);
            case 'b' -> Optional.of(BLOCKED_BY_OCC_KILL_SWITCH);
            case '7' -> Optional.of(REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED);
            case '8' -> Optional.of(INVALID_SELL_SHORT_INDICATOR);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
