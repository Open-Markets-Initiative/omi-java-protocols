package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Checks Participant preferences on logout/disconnection of session.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AutoCancel {

    /**
     * Do Not Cancel On Disconnect
     */
    DO_NOT_CANCEL_ON_DISCONNECT((byte) 0),

    /**
     * Check System Preference
     */
    CHECK_SYSTEM_PREFERENCE((byte) 1);

    private static final AutoCancel[] BY_WIRE = new AutoCancel[256];

    static {
        for (AutoCancel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AutoCancel(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AutoCancel get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
