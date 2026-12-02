package omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.enums;

/**
 * Replay response code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResponseCode {

    /**
     * Login Successful
     */
    LOGIN_SUCCESSFUL((short) 0),

    /**
     * Bad Begin Seq No In Resend Request
     */
    BAD_BEGIN_SEQ_NO_IN_RESEND_REQUEST((short) 1),

    /**
     * Bad End Seq No In Resend Request
     */
    BAD_END_SEQ_NO_IN_RESEND_REQUEST((short) 2),

    /**
     * Max replay quota encountered. Please indicate smaller range in request
     */
    MAX_REPLAY_QUOTA_ENCOUNTERED((short) 3);

    private static final ResponseCode[] BY_WIRE = new ResponseCode[256];

    static {
        for (ResponseCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResponseCode(short wire) {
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
    public static ResponseCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
