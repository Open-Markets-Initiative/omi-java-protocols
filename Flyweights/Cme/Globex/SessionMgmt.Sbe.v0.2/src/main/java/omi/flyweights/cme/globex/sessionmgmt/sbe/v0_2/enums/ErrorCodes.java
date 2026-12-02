package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums;

/**
 * Error code for reject reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCodes {

    /**
     * Failed authentication
     */
    HMAC_REJECT((short) 0),

    /**
     * Failed required field validation
     */
    INVALID_VALUE((short) 1),

    /**
     * Slow connection
     */
    SLOW_CONNECTION((short) 2),

    /**
     * Unexpected request, see Reason field for details
     */
    OTHER((short) 3);

    private static final ErrorCodes[] BY_WIRE = new ErrorCodes[256];

    static {
        for (ErrorCodes value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ErrorCodes(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ErrorCodes get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
