package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.enums;

/**
 * Complex Mass Liquidity Cancel Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexMassLiquidityCancelStatus {

    /**
     * Complex Mass Liquidity Cancel Successful
     */
    COMPLEX_MASS_LIQUIDITY_CANCEL_SUCCESSFUL(' '),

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
     * All Liquidities Have Already Been Canceled
     */
    ALL_LIQUIDITIES_HAVE_ALREADY_BEEN_CANCELED('N'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Miax Closed Request Cannot Be Completed
     */
    MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Invalid Request
     */
    INVALID_REQUEST('J'),

    /**
     * Feature Not Supported
     */
    FEATURE_NOT_SUPPORTED('E'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Not Requested
     */
    NOT_REQUESTED('Q'),

    /**
     * Attempt To Use Slap For Simple Mass Cancel When Complex Mass Cancel Not N
     */
    ATTEMPT_TO_USE_SLAP_FOR_SIMPLE_MASS_CANCEL_WHEN_COMPLEX_MASS_CANCEL_NOT_N('S'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final ComplexMassLiquidityCancelStatus[] BY_WIRE = new ComplexMassLiquidityCancelStatus[256];

    static {
        for (ComplexMassLiquidityCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplexMassLiquidityCancelStatus(char wire) {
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
    public static ComplexMassLiquidityCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
