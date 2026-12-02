package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Indicates the current session state for the contract as per
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionState {

    /**
     * Pre Open
     */
    PRE_OPEN('P'),

    /**
     * Opened
     */
    OPENED('O'),

    /**
     * Regulatory Halt
     */
    REGULATORY_HALT('R'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Maintenance
     */
    MAINTENANCE('M');

    private static final SessionState[] BY_WIRE = new SessionState[256];

    static {
        for (SessionState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionState(char wire) {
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
    public static SessionState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
