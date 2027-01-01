package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums;

/**
 * clearingInstruction
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingInstructionOptional {

    /**
     * Process_normally__formerly_Systematic_posting_
     */
    PROCESS_NORMALLY_FORMERLY_SYSTEMATIC_POSTING(0),

    /**
     * Manual_mode
     */
    MANUAL_MODE(8),

    /**
     * Automatic_posting_mode
     */
    AUTOMATIC_POSTING_MODE(9),

    /**
     * Automatic_give_up_mode
     */
    AUTOMATIC_GIVE_UP_MODE(10),

    /**
     * Automatic_and_account_authorization
     */
    AUTOMATIC_AND_ACCOUNT_AUTHORIZATION(4008),

    /**
     * Manual_and_account_authorization
     */
    MANUAL_AND_ACCOUNT_AUTHORIZATION(4009),

    /**
     * Give_up_to_single_firm
     */
    GIVE_UP_TO_SINGLE_FIRM(4010),

    /**
     * clearingInstruction
     */
    NO_VALUE(65535);

    private static final ClearingInstructionOptional[] VALUES = values();

    private final int wire;

    ClearingInstructionOptional(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ClearingInstructionOptional get(int wire) {
        for (ClearingInstructionOptional value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
