package omi.miax.pearloptions.expressorders.meo.v2_1_a.enums;

import java.util.Optional;

/**
 * Cancel reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Line Disconnect Triggered Protection Mass Cancel
     */
    LINE_DISCONNECT_TRIGGERED_PROTECTION_MASS_CANCEL('L', "Line Disconnect Triggered Protection Mass Cancel"),

    /**
     * Individual order cancel or Mass Cancel
     */
    PEARL_HELP_DESK_INITIATED_CANCEL('B', "Individual order cancel or Mass Cancel"),

    /**
     * Firm Initiated Mass Cancel
     */
    FIRM_INITIATED_MASS_CANCEL('U', "Firm Initiated Mass Cancel"),

    /**
     * Pearl Initiated Mass Cancel Due To Arm Protection
     */
    PEARL_INITIATED_MASS_CANCEL_DUE_TO_ARM_PROTECTION('R', "Pearl Initiated Mass Cancel Due To Arm Protection"),

    /**
     * Rpm Binary Order Rate Protection Trigger Mass Cancel
     */
    RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER_MASS_CANCEL('O', "Rpm Binary Order Rate Protection Trigger Mass Cancel"),

    /**
     * Rpm Binary Order Executed Contracts Rate Protection Trigger Mass Cancel
     */
    RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER_MASS_CANCEL('T', "Rpm Binary Order Executed Contracts Rate Protection Trigger Mass Cancel"),

    /**
     * Arm 2 Firm Level Protection Initiated Mass Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_CANCEL('F', "Arm 2 Firm Level Protection Initiated Mass Cancel"),

    /**
     * Price Protection Canceled
     */
    PRICE_PROTECTION_CANCELED('A', "Price Protection Canceled"),

    /**
     * Cancel Of Resting Order Crossed By Opposite Side Order Of Same Mpid Or Firm
     */
    CANCEL_OF_RESTING_ORDER_CROSSED_BY_OPPOSITE_SIDE_ORDER_OF_SAME_MPID_OR_FIRM('C', "Cancel Of Resting Order Crossed By Opposite Side Order Of Same Mpid Or Firm"),

    /**
     * Luld Canceled
     */
    LULD_CANCELED('D', "Luld Canceled"),

    /**
     * Canceled By User With Cancel Or Replace Request
     */
    CANCELED_BY_USER_WITH_CANCEL_OR_REPLACE_REQUEST('J', "Canceled By User With Cancel Or Replace Request"),

    /**
     * Canceled Due To Replace Request While Blocked By Rpm Protection
     */
    CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_RPM_PROTECTION('M', "Canceled Due To Replace Request While Blocked By Rpm Protection"),

    /**
     * Post Only Canceled Due To Locking Or Crossing Managed Interest On The Opposite Side
     */
    POST_ONLY_CANCELED_DUE_TO_LOCKING_OR_CROSSING_MANAGED_INTEREST_ON_THE_OPPOSITE_SIDE('P', "Post Only Canceled Due To Locking Or Crossing Managed Interest On The Opposite Side"),

    /**
     * Cancel For Unexecuted Part Of Order
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_ORDER('S', "Cancel For Unexecuted Part Of Order"),

    /**
     * Canceled Due To Single Side Liquidity Protection Trigger
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('Q', "Canceled Due To Single Side Liquidity Protection Trigger"),

    /**
     * A R Order Cancelled Due To Rejection Of An A R Replace Request
     */
    AR_ORDER_CANCELLED_DUE_TO_REJECTION_OF_AN_AR_REPLACE_REQUEST('G', "A R Order Cancelled Due To Rejection Of An A R Replace Request"),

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
            case 'L' -> Optional.of(LINE_DISCONNECT_TRIGGERED_PROTECTION_MASS_CANCEL);
            case 'B' -> Optional.of(PEARL_HELP_DESK_INITIATED_CANCEL);
            case 'U' -> Optional.of(FIRM_INITIATED_MASS_CANCEL);
            case 'R' -> Optional.of(PEARL_INITIATED_MASS_CANCEL_DUE_TO_ARM_PROTECTION);
            case 'O' -> Optional.of(RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER_MASS_CANCEL);
            case 'T' -> Optional.of(RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER_MASS_CANCEL);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_CANCEL);
            case 'A' -> Optional.of(PRICE_PROTECTION_CANCELED);
            case 'C' -> Optional.of(CANCEL_OF_RESTING_ORDER_CROSSED_BY_OPPOSITE_SIDE_ORDER_OF_SAME_MPID_OR_FIRM);
            case 'D' -> Optional.of(LULD_CANCELED);
            case 'J' -> Optional.of(CANCELED_BY_USER_WITH_CANCEL_OR_REPLACE_REQUEST);
            case 'M' -> Optional.of(CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_RPM_PROTECTION);
            case 'P' -> Optional.of(POST_ONLY_CANCELED_DUE_TO_LOCKING_OR_CROSSING_MANAGED_INTEREST_ON_THE_OPPOSITE_SIDE);
            case 'S' -> Optional.of(CANCEL_FOR_UNEXECUTED_PART_OF_ORDER);
            case 'Q' -> Optional.of(CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER);
            case 'G' -> Optional.of(AR_ORDER_CANCELLED_DUE_TO_REJECTION_OF_AN_AR_REPLACE_REQUEST);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
