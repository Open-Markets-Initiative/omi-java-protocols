package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_b.enums;

/**
 * Trigger reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Line Disconnect Triggered Protection
     */
    LINE_DISCONNECT_TRIGGERED_PROTECTION('L'),

    /**
     * Pearl Help Desk Triggered Protection
     */
    PEARL_HELP_DESK_TRIGGERED_PROTECTION('B'),

    /**
     * Firm Initiated Standard Hybrid Mass Cancel
     */
    FIRM_INITIATED_STANDARD_HYBRID_MASS_CANCEL('U'),

    /**
     * Arm Triggered Protection
     */
    ARM_TRIGGERED_PROTECTION('R'),

    /**
     * Rpm Binary Order Rate Protection Trigger
     */
    RPM_BINARY_ORDER_RATE_PROTECTION_TRIGGER('O'),

    /**
     * Rpm Binary Order Executed Contracts Rate Protection Trigger
     */
    RPM_BINARY_ORDER_EXECUTED_CONTRACTS_RATE_PROTECTION_TRIGGER('T'),

    /**
     * Arm 2 Firm Level Protection Initiated Hybrid Mass Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_HYBRID_MASS_CANCEL('F'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('J'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final TriggerReason[] BY_WIRE = new TriggerReason[256];

    static {
        for (TriggerReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerReason(char wire) {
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
    public static TriggerReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
