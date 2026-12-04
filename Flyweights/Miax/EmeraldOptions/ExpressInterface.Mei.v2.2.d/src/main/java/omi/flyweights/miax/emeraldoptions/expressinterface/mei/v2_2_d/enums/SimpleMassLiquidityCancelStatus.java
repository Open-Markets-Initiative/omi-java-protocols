package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

/**
 * Simple Mass Liquidity Cancel Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassLiquidityCancelStatus {

    /**
     * Simple Mass Liquidity Cancel Successful
     */
    SIMPLE_MASS_LIQUIDITY_CANCEL_SUCCESSFUL(' '),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Simple Mass Liquidity Cancel Still In Progress
     */
    SIMPLE_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS('I'),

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
     * Emerald Closed Request Cannot Be Completed
     */
    EMERALD_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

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
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final SimpleMassLiquidityCancelStatus[] BY_WIRE = new SimpleMassLiquidityCancelStatus[256];

    static {
        for (SimpleMassLiquidityCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleMassLiquidityCancelStatus(char wire) {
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
    public static SimpleMassLiquidityCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
