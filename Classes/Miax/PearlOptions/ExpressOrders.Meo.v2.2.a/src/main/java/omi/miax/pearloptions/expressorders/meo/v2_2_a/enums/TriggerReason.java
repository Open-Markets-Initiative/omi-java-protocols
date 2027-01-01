package omi.miax.pearloptions.expressorders.meo.v2_2_a.enums;

import java.util.Optional;

/**
 * Trigger reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Line Disconnect Triggered Protection
     */
    LINE_DISCONNECT_TRIGGERED_PROTECTION('L', "Line Disconnect Triggered Protection"),

    /**
     * Pearl Help Desk Triggered Protection
     */
    PEARL_HELP_DESK_TRIGGERED_PROTECTION('B', "Pearl Help Desk Triggered Protection"),

    /**
     * Firm Initiated Standard Hybrid Mass Cancel
     */
    FIRM_INITIATED_STANDARD_HYBRID_MASS_CANCEL('U', "Firm Initiated Standard Hybrid Mass Cancel"),

    /**
     * Arm Triggered Protection
     */
    ARM_TRIGGERED_PROTECTION('R', "Arm Triggered Protection"),

    /**
     * Rpm Binary Order Rate Protection Trigger
     */
    RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER('O', "Rpm Binary Order Rate Protection Trigger"),

    /**
     * Rpm Binary Order Executed Contracts Rate Protection Trigger
     */
    RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER('T', "Rpm Binary Order Executed Contracts Rate Protection Trigger"),

    /**
     * Arm 2 Firm Level Protection Initiated Hybrid Mass Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_HYBRID_MASS_CANCEL('F', "Arm 2 Firm Level Protection Initiated Hybrid Mass Cancel"),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('J', "Reserved For Future Use"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    TriggerReason(char wire, String description) {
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
    public static Optional<TriggerReason> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LINE_DISCONNECT_TRIGGERED_PROTECTION);
            case 'B' -> Optional.of(PEARL_HELP_DESK_TRIGGERED_PROTECTION);
            case 'U' -> Optional.of(FIRM_INITIATED_STANDARD_HYBRID_MASS_CANCEL);
            case 'R' -> Optional.of(ARM_TRIGGERED_PROTECTION);
            case 'O' -> Optional.of(RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER);
            case 'T' -> Optional.of(RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_HYBRID_MASS_CANCEL);
            case 'J' -> Optional.of(RESERVED_FOR_FUTURE_USE);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
