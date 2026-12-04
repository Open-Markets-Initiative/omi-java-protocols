package omi.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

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
     * Trading halt.
     */
    TRADING_HALT('T', "Trading halt.");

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
            default -> Optional.empty();
        };
    }
}
