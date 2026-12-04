package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8.enums;

/**
 * Trigger Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Exchange Initiated Mass Quote Cancel
     */
    EXCHANGE_INITIATED_MASS_QUOTE_CANCEL('E'),

    /**
     * Firm Initiated Mass Quote Cancel
     */
    FIRM_INITIATED_MASS_QUOTE_CANCEL('U'),

    /**
     * Arm Triggered Protection
     */
    ARM_TRIGGERED_PROTECTION('R'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T'),

    /**
     * Kill Switch Protection Is In Effect Future Use
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE('K'),

    /**
     * Arm 2 Firm Level Protection Initiated Mass Quote Cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL('F'),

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
