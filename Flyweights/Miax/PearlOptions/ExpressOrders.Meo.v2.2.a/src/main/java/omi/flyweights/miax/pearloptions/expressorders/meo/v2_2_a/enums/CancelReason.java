package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums;

/**
 * Cancel reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Line Disconnect Triggered Protection Standard Hybrid Mass Cancel
     */
    LINE_DISCONNECT_TRIGGERED_PROTECTION_STANDARD_HYBRID_MASS_CANCEL('L'),

    /**
     * Individual order cancel or Standard Mass Cancel
     */
    PEARL_HELP_DESK_INITIATED_CANCEL('B'),

    /**
     * Firm Initiated Standard Hybrid Mass Cancel
     */
    FIRM_INITIATED_STANDARD_HYBRID_MASS_CANCEL('U'),

    /**
     * Pearl Initiated Hybrid Mass Cancel Due To Arm Protection
     */
    PEARL_INITIATED_HYBRID_MASS_CANCEL_DUE_TO_ARM_PROTECTION('R'),

    /**
     * Rpm Binary Order Rate Protection Trigger Standard Mass Cancel
     */
    RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER_STANDARD_MASS_CANCEL('O'),

    /**
     * Rpm Binary Order Executed Contracts Rate Protection Trigger Standard Mass Cancel
     */
    RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER_STANDARD_MASS_CANCEL('T'),

    /**
     * Arm 2 Firm Level Protection Initiated Hybrid Mass Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_HYBRID_MASS_CANCEL('F'),

    /**
     * Price Protection Canceled
     */
    PRICE_PROTECTION_CANCELED('A'),

    /**
     * Cancel Of Resting Order Crossed By Opposite Side Order Of Same Mpid Or Firm
     */
    CANCEL_OF_RESTING_ORDER_CROSSED_BY_OPPOSITE_SIDE_ORDER_OF_SAME_MPID_OR_FIRM('C'),

    /**
     * Luld Canceled
     */
    LULD_CANCELED('D'),

    /**
     * Canceled By User With Cancel Or Replace Request
     */
    CANCELED_BY_USER_WITH_CANCEL_OR_REPLACE_REQUEST('J'),

    /**
     * Canceled Due To Replace Request While Blocked By Rpm Protection
     */
    CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_RPM_PROTECTION('M'),

    /**
     * Post Only Canceled Due To Locking Or Crossing Managed Interest On The Opposite Side
     */
    POST_ONLY_CANCELED_DUE_TO_LOCKING_OR_CROSSING_MANAGED_INTEREST_ON_THE_OPPOSITE_SIDE('P'),

    /**
     * Cancel For Unexecuted Part Of Order
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_ORDER('S'),

    /**
     * Canceled Due To Single Side Liquidity Protection Trigger
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('Q'),

    /**
     * A R Order Cancelled Due To Rejection Of An A R Replace Request
     */
    AR_ORDER_CANCELLED_DUE_TO_REJECTION_OF_AN_AR_REPLACE_REQUEST('G'),

    /**
     * Firm Initiated Slap Protection
     */
    FIRM_INITIATED_SLAP_PROTECTION('H'),

    /**
     * Standard Order Canceled Due To Replace Request While Blocked By Slap Protection
     */
    STANDARD_ORDER_CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_SLAP_PROTECTION('I'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
