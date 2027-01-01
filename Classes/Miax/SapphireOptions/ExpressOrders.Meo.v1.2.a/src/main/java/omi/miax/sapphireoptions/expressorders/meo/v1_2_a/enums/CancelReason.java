package omi.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

import java.util.Optional;

/**
 * Cancel reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Individual order cancel
     */
    SAPPHIRE_HELP_DESK_INITIATED_CANCEL('B', "Individual order cancel"),

    /**
     * Auto Replace Order Canceled Due To Reject Of The Replacement Request
     */
    AUTO_REPLACE_ORDER_CANCELED_DUE_TO_REJECT_OF_THE_REPLACEMENT_REQUEST('G', "Auto Replace Order Canceled Due To Reject Of The Replacement Request"),

    /**
     * Only applicable to Complex Binary Orders
     */
    COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO('K', "Only applicable to Complex Binary Orders"),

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
     * Only applicable to IOC Complex Binary Order
     */
    STRATEGY_IS_NOT_OPEN_FOR_TRADING('E', "Only applicable to IOC Complex Binary Order"),

    /**
     * Standard Order Is Canceled As A Result Of Cancel Replace Request
     */
    STANDARD_ORDER_IS_CANCELED_AS_A_RESULT_OF_CANCEL_REPLACE_REQUEST('J', "Standard Order Is Canceled As A Result Of Cancel Replace Request"),

    /**
     * Cancel For Unexecuted Part Of Order
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_ORDER('S', "Cancel For Unexecuted Part Of Order"),

    /**
     * Canceled Due To Single Side Liquidity Protection Trigger
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('Q', "Canceled Due To Single Side Liquidity Protection Trigger"),

    /**
     * Standard Order Canceled Due To Replace Request While Blocked By Slap Protection
     */
    STANDARD_ORDER_CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_SLAP_PROTECTION('I', "Standard Order Canceled Due To Replace Request While Blocked By Slap Protection"),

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
            case 'B' -> Optional.of(SAPPHIRE_HELP_DESK_INITIATED_CANCEL);
            case 'G' -> Optional.of(AUTO_REPLACE_ORDER_CANCELED_DUE_TO_REJECT_OF_THE_REPLACEMENT_REQUEST);
            case 'K' -> Optional.of(COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO);
            case 'A' -> Optional.of(PRICE_PROTECTION_CANCELED);
            case 'C' -> Optional.of(CANCEL_OF_RESTING_ORDER_CROSSED_BY_OPPOSITE_SIDE_ORDER_OF_SAME_MPID_OR_FIRM);
            case 'D' -> Optional.of(LULD_CANCELED);
            case 'E' -> Optional.of(STRATEGY_IS_NOT_OPEN_FOR_TRADING);
            case 'J' -> Optional.of(STANDARD_ORDER_IS_CANCELED_AS_A_RESULT_OF_CANCEL_REPLACE_REQUEST);
            case 'S' -> Optional.of(CANCEL_FOR_UNEXECUTED_PART_OF_ORDER);
            case 'Q' -> Optional.of(CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER);
            case 'I' -> Optional.of(STANDARD_ORDER_CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_SLAP_PROTECTION);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
