package omi.miax.miaxoptions.expressinterface.mei.v1_8.enums;

import java.util.Optional;

/**
 * Trigger Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Exchange Initiated Mass Quote Cancel
     */
    EXCHANGE_INITIATED_MASS_QUOTE_CANCEL('E', "Exchange Initiated Mass Quote Cancel"),

    /**
     * Firm Initiated Mass Quote Cancel
     */
    FIRM_INITIATED_MASS_QUOTE_CANCEL('U', "Firm Initiated Mass Quote Cancel"),

    /**
     * Arm Triggered Protection
     */
    ARM_TRIGGERED_PROTECTION('R', "Arm Triggered Protection"),

    /**
     * Trading Halt
     */
    TRADING_HALT('T', "Trading Halt"),

    /**
     * Kill Switch Protection Is In Effect Future Use
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE('K', "Kill Switch Protection Is In Effect Future Use"),

    /**
     * Arm 2 Firm Level Protection Initiated Mass Quote Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL('F', "Arm 2 Firm Level Protection Initiated Mass Quote Cancel"),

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
            case 'E' -> Optional.of(EXCHANGE_INITIATED_MASS_QUOTE_CANCEL);
            case 'U' -> Optional.of(FIRM_INITIATED_MASS_QUOTE_CANCEL);
            case 'R' -> Optional.of(ARM_TRIGGERED_PROTECTION);
            case 'T' -> Optional.of(TRADING_HALT);
            case 'K' -> Optional.of(KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
