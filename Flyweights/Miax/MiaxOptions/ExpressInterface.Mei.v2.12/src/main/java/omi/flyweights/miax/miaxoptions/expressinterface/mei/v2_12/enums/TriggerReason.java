package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Trigger Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Exchange initiated mass quote cancel / Exchange initiated mass liquidity cancel
     */
    EXCHANGE_INITIATED_MASS_QUOTE_CANCEL('E'),

    /**
     * Line Disconnect Initiated Mass Quote Cancel
     */
    LINE_DISCONNECT_INITIATED_MASS_QUOTE_CANCEL('D'),

    /**
     * Firm initiated mass quote cancel / Firm initiated mass liquidity cancel
     */
    FIRM_INITIATED_MASS_QUOTE_CANCEL('U'),

    /**
     * ARM triggered protection / Reserved for future use
     */
    ARM_TRIGGERED_PROTECTION('R'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T'),

    /**
     * Kill Switch Protection is in effect (Future Use) / Kill Switch Protection is in effect
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE('K'),

    /**
     * ARM2 Firm level protection initiated mass quote cancel / ARM2 Firm level protection initiated mass liquidity cancel
     */
    ARM_2_FIRM_LEVEL_PROTECTION_INITIATED_MASS_QUOTE_CANCEL('F'),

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
