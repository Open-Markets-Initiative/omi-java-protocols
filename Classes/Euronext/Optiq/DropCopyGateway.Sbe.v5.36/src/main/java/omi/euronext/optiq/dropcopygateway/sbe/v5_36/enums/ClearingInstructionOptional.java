package omi.euronext.optiq.dropcopygateway.sbe.v5_36.enums;

import java.util.Optional;

/**
 * clearingInstruction
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingInstructionOptional {

    /**
     * Process_normally__formerly_Systematic_posting_
     */
    PROCESS_NORMALLY_FORMERLY_SYSTEMATIC_POSTING(0, "Process_normally__formerly_Systematic_posting_"),

    /**
     * Manual_mode
     */
    MANUAL_MODE(8, "Manual_mode"),

    /**
     * Automatic_posting_mode
     */
    AUTOMATIC_POSTING_MODE(9, "Automatic_posting_mode"),

    /**
     * Automatic_give_up_mode
     */
    AUTOMATIC_GIVE_UP_MODE(10, "Automatic_give_up_mode"),

    /**
     * Automatic_and_account_authorization
     */
    AUTOMATIC_AND_ACCOUNT_AUTHORIZATION(4008, "Automatic_and_account_authorization"),

    /**
     * Manual_and_account_authorization
     */
    MANUAL_AND_ACCOUNT_AUTHORIZATION(4009, "Manual_and_account_authorization"),

    /**
     * Give_up_to_single_firm
     */
    GIVE_UP_TO_SINGLE_FIRM(4010, "Give_up_to_single_firm"),

    /**
     * clearingInstruction
     */
    NO_VALUE(65535, "clearingInstruction");

    private final int wire;

    private final String description;

    ClearingInstructionOptional(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<ClearingInstructionOptional> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(PROCESS_NORMALLY_FORMERLY_SYSTEMATIC_POSTING);
            case 8 -> Optional.of(MANUAL_MODE);
            case 9 -> Optional.of(AUTOMATIC_POSTING_MODE);
            case 10 -> Optional.of(AUTOMATIC_GIVE_UP_MODE);
            case 4008 -> Optional.of(AUTOMATIC_AND_ACCOUNT_AUTHORIZATION);
            case 4009 -> Optional.of(MANUAL_AND_ACCOUNT_AUTHORIZATION);
            case 4010 -> Optional.of(GIVE_UP_TO_SINGLE_FIRM);
            case 65535 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
