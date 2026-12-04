package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8.enums;

/**
 * Quote Protection Reset Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteProtectionResetStatus {

    /**
     * Quote Protection Reset Successful
     */
    QUOTE_PROTECTION_RESET_SUCCESSFUL(' '),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Mass Quote Cancel Still In Progress
     */
    MASS_QUOTE_CANCEL_STILL_IN_PROGRESS('I'),

    /**
     * Halt Triggered Cleanup Of Quotes Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_QUOTES_STILL_IN_PROGRESS('H'),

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
     * Kill Switch Protection Is In Effect Future Use
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT_FUTURE_USE('K'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final QuoteProtectionResetStatus[] BY_WIRE = new QuoteProtectionResetStatus[256];

    static {
        for (QuoteProtectionResetStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteProtectionResetStatus(char wire) {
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
    public static QuoteProtectionResetStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
