package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Simple Liquidity Protection Reset Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleLiquidityProtectionResetStatus {

    /**
     * Simple Liquidity Protection Reset Successful
     */
    SIMPLE_LIQUIDITY_PROTECTION_RESET_SUCCESSFUL(' '),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Simple Mass Liquidity Cancel Still In Progress
     */
    SIMPLE_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS('I'),

    /**
     * Halt Triggered Cleanup Of Liquidates Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_LIQUIDATES_STILL_IN_PROGRESS('H'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Miax Closed Request Cannot Be Completed
     */
    MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Arm 2 Underlying Level Protection Is In Effect
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT('A'),

    /**
     * Arm 2 Firm Level Protection Is In Effect
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F'),

    /**
     * Kill Switch Protection Is In Effect
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT('K'),

    /**
     * Feature Not Supported
     */
    FEATURE_NOT_SUPPORTED('E'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Invalid Request
     */
    INVALID_REQUEST('J'),

    /**
     * Not Requested
     */
    NOT_REQUESTED('Q'),

    /**
     * Slap Codes Were Not Provided In The Request
     */
    SLAP_CODES_WERE_NOT_PROVIDED_IN_THE_REQUEST('B'),

    /**
     * Slap Reset While Standardhybrid Mass Cancel Is Active
     */
    SLAP_RESET_WHILE_STANDARDHYBRID_MASS_CANCEL_IS_ACTIVE('D'),

    /**
     * Attempt to reset SLAP for Simple Liquidity Reset when Complex Liquidity Reset not N.
     */
    ATTEMPT_TO_RESET_SLAP_FOR_SIMPLE_LIQUIDITY_RESET_WHEN_COMPLEX_LIQUIDITY_RESET_NOT_N('S'),

    /**
     * Slap Feature Disabled
     */
    SLAP_FEATURE_DISABLED('R'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final SimpleLiquidityProtectionResetStatus[] BY_WIRE = new SimpleLiquidityProtectionResetStatus[256];

    static {
        for (SimpleLiquidityProtectionResetStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleLiquidityProtectionResetStatus(char wire) {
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
    public static SimpleLiquidityProtectionResetStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
