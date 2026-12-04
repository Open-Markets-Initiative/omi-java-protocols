package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * Complex Liquidity Protection Reset Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexLiquidityProtectionResetStatus {

    /**
     * Complex Liquidity Protection Reset Successful
     */
    COMPLEX_LIQUIDITY_PROTECTION_RESET_SUCCESSFUL(' '),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Complex Mass Liquidity Cancel Still In Progress
     */
    COMPLEX_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS('I'),

    /**
     * Halt Triggered Cleanup Of Liquidities Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_LIQUIDITIES_STILL_IN_PROGRESS('H'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Emerald Closed Request Cannot Be Completed
     */
    EMERALD_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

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
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final ComplexLiquidityProtectionResetStatus[] BY_WIRE = new ComplexLiquidityProtectionResetStatus[256];

    static {
        for (ComplexLiquidityProtectionResetStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplexLiquidityProtectionResetStatus(char wire) {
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
    public static ComplexLiquidityProtectionResetStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
