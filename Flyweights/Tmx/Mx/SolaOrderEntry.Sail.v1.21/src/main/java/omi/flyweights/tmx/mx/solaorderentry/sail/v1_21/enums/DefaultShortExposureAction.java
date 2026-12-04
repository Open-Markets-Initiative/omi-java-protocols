package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DefaultShortExposureAction {

    /**
     * Not Set Message Does Not Modify The Limit
     */
    NOT_SET('?'),

    /**
     * Enforce Limit By Rejecting And Eliminating Orders When Limit Is Reached
     */
    ENFORCE_LIMIT('E'),

    /**
     * None Limit Is Disabled
     */
    NONE('N'),

    /**
     * Warning By Sending An Mn Risk Limits Usage Message When Limit Is Reached
     */
    WARNING('W');

    private static final DefaultShortExposureAction[] BY_WIRE = new DefaultShortExposureAction[256];

    static {
        for (DefaultShortExposureAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DefaultShortExposureAction(char wire) {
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
    public static DefaultShortExposureAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
