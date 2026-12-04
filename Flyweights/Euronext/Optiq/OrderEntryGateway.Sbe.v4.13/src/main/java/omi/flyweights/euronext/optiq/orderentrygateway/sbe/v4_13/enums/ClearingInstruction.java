package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.enums;

/**
 * clearingInstruction
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingInstruction {

    /**
     * Process_normally__formerly_Systematic_posting_
     */
    PROCESSNORMALLYFORMERLY_SYSTEMATICPOSTING(0),

    /**
     * Manual_mode
     */
    MANUALMODE(8),

    /**
     * Automatic_posting_mode
     */
    AUTOMATICPOSTINGMODE(9),

    /**
     * Automatic_give_up_mode
     */
    AUTOMATICGIVEUPMODE(10),

    /**
     * Automatic_and_account_authorization
     */
    AUTOMATICANDACCOUNTAUTHORIZATION(4008),

    /**
     * Manual_and_account_authorization
     */
    MANUALANDACCOUNTAUTHORIZATION(4009),

    /**
     * Give_up_to_single_firm
     */
    GIVEUPTOSINGLEFIRM(4010),

    /**
     * clearingInstruction
     */
    NO_VALUE(65535);

    private static final ClearingInstruction[] VALUES = values();

    private final int wire;

    ClearingInstruction(int wire) {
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
    public static ClearingInstruction get(int wire) {
        for (ClearingInstruction value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
