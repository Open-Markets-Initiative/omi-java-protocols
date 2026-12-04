package omi.miax.miaxoptions.expressinterface.mei.v2_12.enums;

import java.util.Optional;

/**
 * Trigger Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Exchange initiated mass quote cancel / Exchange initiated mass liquidity cancel
     */
    EXCHANGE_INITIATED_MASS_QUOTE_CANCEL('E', "Exchange initiated mass quote cancel / Exchange initiated mass liquidity cancel"),

    /**
     * Line Disconnect Initiated Mass Quote Cancel
     */
    LINE_DISCONNECT_INITIATED_MASS_QUOTE_CANCEL('D', "Line Disconnect Initiated Mass Quote Cancel"),

    /**
     * Firm initiated mass quote cancel / Firm initiated mass liquidity cancel
     */
    FIRM_INITIATED_MASS_QUOTE_CANCEL('U', "Firm initiated mass quote cancel / Firm initiated mass liquidity cancel"),

    /**
     * ARM triggered protection / Reserved for future use
     */
    ARM_TRIGGERED_PROTECTION('R', "ARM triggered protection / Reserved for future use"),

    /**
     * Trading Halt
     */
    TRADING_HALT('T', "Trading Halt"),

    /**
     * Kill Switch Protection is in effect (Future Use) / Kill Switch Protection is in effect
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE('K', "Kill Switch Protection is in effect (Future Use) / Kill Switch Protection is in effect"),

    /**
     * ARM2 Firm level protection initiated mass quote cancel / ARM2 Firm level protection initiated mass liquidity cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL('F', "ARM2 Firm level protection initiated mass quote cancel / ARM2 Firm level protection initiated mass liquidity cancel"),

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
            case 'E' -> Optional.of(EXCHANGE_INITIATED_MASS_QUOTE_CANCEL);
            case 'D' -> Optional.of(LINE_DISCONNECT_INITIATED_MASS_QUOTE_CANCEL);
            case 'U' -> Optional.of(FIRM_INITIATED_MASS_QUOTE_CANCEL);
            case 'R' -> Optional.of(ARM_TRIGGERED_PROTECTION);
            case 'T' -> Optional.of(TRADING_HALT);
            case 'K' -> Optional.of(KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL);
            case 'J' -> Optional.of(RESERVED_FOR_FUTURE_USE);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
